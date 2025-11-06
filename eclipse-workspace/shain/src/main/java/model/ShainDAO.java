package model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

/**
 * DAO(Data Access Object): データベースへのアクセスを行うクラス
 */
public class ShainDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("IH13AXX_JV31_29_05_PU");

    /** 全件検索（JPQL） */
    public List<Shain> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT s FROM Shain s", Shain.class).getResultList();
        } finally {
            em.close();
        }
    }

    /** IDで1件取得 */
    public Shain findById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Shain.class, id);
        } finally {
            em.close();
        }
    }

    /** 社員追加 */
    public void insert(Shain shain) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(shain);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /** 社員更新 */
    public void update(Shain shain) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(shain);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /** 社員削除 */
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Shain shain = em.find(Shain.class, id);
            if (shain != null) {
                em.remove(shain);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Criteria API による絞り込み検索＋ソート
     * @param name 氏名（部分一致）
     * @param gender 性別（完全一致）
     * @param note 備考（部分一致）
     * @param sortField ソート対象フィールド（例："name"）
     * @param ascending 昇順なら true、降順なら false
     * @return 条件に合致する社員一覧
     */
    public List<Shain> findByConditions(String name, String gender, String note, String sortField, boolean ascending) {
        EntityManager em = emf.createEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Shain> cq = cb.createQuery(Shain.class);
            Root<Shain> root = cq.from(Shain.class);

            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isEmpty()) {
                predicates.add(cb.like(root.get("name"), "%" + name + "%"));
            }
            if (gender != null && !gender.isEmpty()) {
                predicates.add(cb.equal(root.get("gender"), gender));
            }
            if (note != null && !note.isEmpty()) {
                predicates.add(cb.like(root.get("note"), "%" + note + "%"));
            }

            if (!predicates.isEmpty()) {
                cq.where(cb.and(predicates.toArray(new Predicate[0])));
            }

            if (sortField != null && !sortField.isEmpty()) {
                if (ascending) {
                    cq.orderBy(cb.asc(root.get(sortField)));
                } else {
                    cq.orderBy(cb.desc(root.get(sortField)));
                }
            }

            return em.createQuery(cq).getResultList();
        } finally {
            em.close();
        }
    }
}