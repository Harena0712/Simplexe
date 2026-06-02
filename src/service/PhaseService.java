package service;

import java.util.List;

import DAO.PhaseDAO;
import model.Phase;

public class PhaseService {
    public void save(Phase phase) throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        phaseDAO.insert(phase);
    }

    public Phase findById(int id) throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        return phaseDAO.findById(id);
    }

    public void update(Phase phase) throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        phaseDAO.update(phase);
    }

    public void delete(int id) throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        phaseDAO.delete(id);
    }

    public List<Phase> findAll() throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        return phaseDAO.findAll();
    }

    public List<Phase> findByIdProbleme(int idProbleme) throws Exception {
        PhaseDAO phaseDAO = new PhaseDAO();
        return phaseDAO.findByIdProbleme(idProbleme);
    }
}