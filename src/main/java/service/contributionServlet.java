package service;

import com.google.gson.Gson;
import dao.ContributionDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Contribution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/contributions/*")
public class contributionServlet extends HttpServlet {
    private final Gson gson = new Gson();
    private final ContributionDao contributionDao = new ContributionDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("application/json");
        try(BufferedReader reader = request.getReader()){
            Contribution contribution = gson.fromJson(reader, Contribution.class);
            boolean isSaved = contributionDao.saveContribution(contribution);

            if(isSaved){
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"message\":\"Contribution saved successfully\"}");
            } else{
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"error\":\"Failed to insert contribution\"}");
            }
        }
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        response.setContentType("application/json");

        List<Contribution> list = contributionDao.getAllContributions();

        String json = gson.toJson(list);

        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write(json);
    }


    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {

        response.setContentType("application/json");

        String pathInfo = request.getPathInfo();   // example: /5
        int id = Integer.parseInt(pathInfo.substring(1));

        Contribution contribution = gson.fromJson(request.getReader(), Contribution.class);

        boolean updated = contributionDao.updateContribution(id, contribution);

        if (updated) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("{\"message\":\"Updated successfully\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Update failed\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");

        String pathInfo = request.getPathInfo(); // example: /5
        if (pathInfo == null || pathInfo.equals("/")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\":\"ID is missing in URL\"}");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\":\"Invalid ID format\"}");
            return;
        }

        boolean deleted = contributionDao.deleteContribution(id);

        if (deleted) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("{\"message\":\"Contribution deleted successfully\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\":\"Contribution not found or delete failed\"}");
        }
    }
}
