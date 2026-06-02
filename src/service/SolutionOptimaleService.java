package service;

import java.util.List;

import DAO.SolutionOptimaleDAO;
import model.SolutionOptimale;

public class SolutionOptimaleService {
    public void save(SolutionOptimale solutionOptimale) throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        solutionOptimaleDAO.insert(solutionOptimale);
    }

    public SolutionOptimale findById(int id) throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        return solutionOptimaleDAO.findById(id);
    }

    public void update(SolutionOptimale solutionOptimale) throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        solutionOptimaleDAO.update(solutionOptimale);
    }

    public void delete(int id) throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        solutionOptimaleDAO.delete(id);
    }

    public List<SolutionOptimale> findAll() throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        return solutionOptimaleDAO.findAll();
    }

    public SolutionOptimale findByIdProbleme(int idProbleme) throws Exception {
        SolutionOptimaleDAO solutionOptimaleDAO = new SolutionOptimaleDAO();
        return solutionOptimaleDAO.findByIdProbleme(idProbleme);
    }
}