package com.nagrat.servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instances;

@WebServlet("/predict")
public class PredictServlet extends HttpServlet {
    private Classifier classifier;
    private Instances instance;

    public void init() throws ServletException {
        try {
            InputStream istream = getServletContext().getResourceAsStream("/WEB-INF/models/fitness_model.model");
            classifier = (Classifier) weka.core.SerializationHelper.read(istream);
            InputStream arffStream = getServletContext()
                    .getResourceAsStream("/WEB-INF/models/fitness_activities.arff");

            instance = new Instances(new BufferedReader(new InputStreamReader(arffStream)));
            instance.setClassIndex(instance.numAttributes() - 1);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        Object validated = session.getAttribute("validated");
        if (session == null || validated == null) {
            response.sendRedirect("login");
            return;
        }
        request.getRequestDispatcher("/predict.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            double duration = Double.parseDouble(request.getParameter("duration"));
            double distance = Double.parseDouble(request.getParameter("distance"));
            double calories = Double.parseDouble(request.getParameter("calories"));
            String notes = request.getParameter("notes");

            // Create instance
            DenseInstance inst = new DenseInstance(instance.numAttributes());
            inst.setDataset(instance);

            inst.setValue(0, duration);
            inst.setValue(1, distance);
            inst.setValue(2, calories);
            inst.setValue(3, notes);

            // Predict
            double predIndex = classifier.classifyInstance(inst);
            String predictedClass = instance.classAttribute().value((int) predIndex);

            request.setAttribute("prediction", predictedClass);
            request.getRequestDispatcher("/predict_result.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Prediction failed", e);
        }
    }
}
