package service;

import java.util.List;

import DAO.SolutionVariableDAO;
import model.SolutionVariable;

public class SolutionVariableService {
    public void save(SolutionVariable solutionVariable) throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        solutionVariableDAO.insert(solutionVariable);
    }

    public SolutionVariable findById(int id) throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        return solutionVariableDAO.findById(id);
    }

    public void update(SolutionVariable solutionVariable) throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        solutionVariableDAO.update(solutionVariable);
    }

    public void delete(int id) throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        solutionVariableDAO.delete(id);
    }

    public List<SolutionVariable> findAll() throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        return solutionVariableDAO.findAll();
    }

    public List<SolutionVariable> findByIdProbleme(int idProbleme) throws Exception {
        SolutionVariableDAO solutionVariableDAO = new SolutionVariableDAO();
        return solutionVariableDAO.findByIdProbleme(idProbleme);
    }
}