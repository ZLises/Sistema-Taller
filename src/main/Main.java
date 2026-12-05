package main;


import constantes.Estados;
import dao.EmpresaDao;
import dao.RecordatorioDao;
import dao.ReparacionDao;
import dao.VehiculoDao;
import database.DataBaseInitializer;
import model.Empresa;
import model.Recordatorio;
import model.Reparacion;
import model.Vehiculo;
import view.MenuPrincipal;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        try {
            DataBaseInitializer.inicializar();
            
            new MenuPrincipal();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}