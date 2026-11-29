package ma.cnss.portailemployeur.service;

import ma.cnss.portailemployeur.dao.EmployeurDao;
import ma.cnss.portailemployeur.entity.Employeur;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeurService {

    private final EmployeurDao dao;

    public EmployeurService(EmployeurDao dao) {
        this.dao = dao;
    }

    @Transactional
    public int save(Employeur employeur) {
        if (employeur == null) {
            return -1;
        } else if (dao.findByCode(employeur.getCode()) != null) {
            return 0;
        } else {
            dao.save(employeur);
            return 1;
        }
    }

    @Transactional
    public int update(Employeur employeur) {
        if (employeur == null) {
            return -1;
        } else if (dao.findByCode(employeur.getCode()) == null) {
            return 0;
        } else {
            Employeur loaded = dao.findByCode(employeur.getCode());

            loaded.setLibelle(employeur.getLibelle());
            loaded.setDernierePeriodeDeclarationCotisation(
                    employeur.getDernierePeriodeDeclarationCotisation()
            );

            dao.save(loaded);
            return 1;
        }
    }

    @Transactional
    public int deleteByCode(String code) {
        if (code == null || code.isEmpty()) {
            return -1;
        } else if (dao.findByCode(code) == null) {
            return 0;
        } else {
            return dao.deleteByCode(code);
        }
    }

    public Employeur findByCode(String code) {
        if (code == null || code.isEmpty()) {
            return null;
        } else {
            return dao.findByCode(code);
        }
    }

    public List<Employeur> findAll() {
        return dao.findAll();
    }
}