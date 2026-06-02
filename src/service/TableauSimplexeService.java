package service;

import java.util.List;

import DAO.TableauSimplexeDAO;
import model.TableauSimplexe;

public class TableauSimplexeService {
    public void save(TableauSimplexe tableauSimplexe) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        tableauSimplexeDAO.insert(tableauSimplexe);
    }

    public TableauSimplexe findById(int id) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        return tableauSimplexeDAO.findById(id);
    }

    public void update(TableauSimplexe tableauSimplexe) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        tableauSimplexeDAO.update(tableauSimplexe);
    }

    public void delete(int id) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        tableauSimplexeDAO.delete(id);
    }

    public List<TableauSimplexe> findAll() throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        return tableauSimplexeDAO.findAll();
    }

    public List<TableauSimplexe> findByIdPhase(int idPhase) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        return tableauSimplexeDAO.findByIdPhase(idPhase);
    }

    public TableauSimplexe findByIdPhaseNumeroiteraion(int idPhase, int numeroIteration) throws Exception {
        TableauSimplexeDAO tableauSimplexeDAO = new TableauSimplexeDAO();
        return tableauSimplexeDAO.findByIdPhaseNumeroiteraion(idPhase, numeroIteration);
    }
}