package service;

import java.util.List;

import DAO.CoefficientContrainteDAO;
import model.CoefficientContrainte;

public class CoefficientContrainteService {
    public void save(CoefficientContrainte coefficientContrainte) throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        coefficientContrainteDAO.insert(coefficientContrainte);
    }

    public CoefficientContrainte findById(int id) throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        return coefficientContrainteDAO.findById(id);
    }

    public void update(CoefficientContrainte coefficientContrainte) throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        coefficientContrainteDAO.update(coefficientContrainte);
    }

    public void delete(int id) throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        coefficientContrainteDAO.delete(id);
    }

    public List<CoefficientContrainte> findAll() throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        return coefficientContrainteDAO.findAll();
    }

    public List<CoefficientContrainte> findByIdContrainte(int idProbleme) throws Exception {
        CoefficientContrainteDAO coefficientContrainteDAO = new CoefficientContrainteDAO();
        return coefficientContrainteDAO.findByIdContrainte(idProbleme);
    }
}