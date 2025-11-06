package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Shain;
import model.ShainDAO;

public class ShainMaintenance extends HttpServlet {

    private ShainDAO shainDAO = new ShainDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action == null ? "list" : action) {
            case "add":
                RequestDispatcher dispatcherAdd = request.getRequestDispatcher("/WEB-INF/shain_touroku.jsp");
                dispatcherAdd.forward(request, response);
                break;

            case "edit":
                int editId = Integer.parseInt(request.getParameter("id"));
                Shain editShain = shainDAO.findById(editId);
                request.setAttribute("shain", editShain);
                RequestDispatcher dispatcherEdit = request.getRequestDispatcher("/WEB-INF/shain_edit.jsp");
                dispatcherEdit.forward(request, response);
                break;

            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                Shain deleteShain = shainDAO.findById(deleteId);
                request.setAttribute("shain", deleteShain);
                RequestDispatcher dispatcherDelete = request.getRequestDispatcher("/WEB-INF/shain_delete.jsp");
                dispatcherDelete.forward(request, response);
                break;

            default:
                // 絞り込み検索とソート
                String name = request.getParameter("name");
                String gender = request.getParameter("gender");
                String note = request.getParameter("note");
                String sortField = request.getParameter("sortField");
                String sortOrder = request.getParameter("sortOrder");
                boolean ascending = !"desc".equalsIgnoreCase(sortOrder);

                List<Shain> listShain = shainDAO.findByConditions(name, gender, note, sortField, ascending);
                request.setAttribute("shainList", listShain);

                // 検索条件を画面に戻す
                request.setAttribute("name", name);
                request.setAttribute("gender", gender);
                request.setAttribute("note", note);
                request.setAttribute("sortField", sortField);
                request.setAttribute("sortOrder", sortOrder);

                RequestDispatcher dispatcherList = request.getRequestDispatcher("/WEB-INF/shain_list.jsp");
                dispatcherList.forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "list";
        }

        String idStr = null;
        String name = null;
        String gender = null;
        String note = null;
        Shain shain = new Shain();

        switch (action) {
            case "add":
                name = request.getParameter("shimei");
                gender = request.getParameter("seibetsu");
                note = request.getParameter("bikou");

                if (name == null || name.trim().isEmpty() ||
                    gender == null || gender.trim().isEmpty()) {
                    request.setAttribute("shimeiError", "氏名と性別は必須です");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/shain_touroku.jsp");
                    dispatcher.forward(request, response);
                    return;
                }

                shain.setName(name);
                shain.setGender(gender);
                shain.setNote(note);

                shainDAO.insert(shain);
                response.sendRedirect(request.getContextPath() + "/maintenance?action=list");
                break;

            case "update":
                idStr = request.getParameter("id");
                name = request.getParameter("shimei");
                gender = request.getParameter("seibetsu");
                note = request.getParameter("bikou");

                if (idStr == null || idStr.trim().isEmpty() ||
                    name == null || name.trim().isEmpty() ||
                    gender == null || gender.trim().isEmpty()) {
                    request.setAttribute("shimeiError", "氏名と性別は必須です");
                    RequestDispatcher dispatcherEdit = request.getRequestDispatcher("/WEB-INF/shain_edit.jsp");
                    dispatcherEdit.forward(request, response);
                    return;
                }

                shain.setId(Integer.parseInt(idStr));
                shain.setName(name);
                shain.setGender(gender);
                shain.setNote(note);

                shainDAO.update(shain);
                response.sendRedirect(request.getContextPath() + "/maintenance?action=list");
                break;

            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                shainDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/maintenance?action=list");
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/maintenance");
                break;
        }
    }
}