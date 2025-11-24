package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

public class TCSWPractica01 {

    public static void main(String[] args) {
        //        Ejemplo ej = new Ejemplo();
        //        ej.suma();
        //        System.out.println("ej");
        //        
        //        System.out.println("Hello World!");
        //            Mensaje m;
        //            m = new Saludo();
        //            m.imprimir();
        //
        //            m = new Despedida();
        //            m.imprimir();
        //
        //            m = new Mensaje() {
        //                @Override
        //                public void msg() {
        //                    System.out.println("Otro mensaje (anonimo)");
        //                }
        //            };

        //        IMensaje m;
        //        m = new SaludoI();
        //        m.imprimir();
        //
        //        m = new DespedidaI();
        //        m.imprimir();
        //
        //        m = new IMensaje() {
        //            @Override
        //            public void imprimir() {
        //                System.out.println("Otro msg...");
        //            }
        //        };
        ////        m.imprimir();
        //        SingletonSample.principal();
        //        SingletonSample.a = 10;
        //
        //        SingletonSampleDos sin = SingletonSampleDos.getInstance();
        //        SingletonSampleDos sin2 = SingletonSampleDos.getInstance();
        //        SingletonSampleDos sin3 = SingletonSampleDos.getInstance();
        //        SingletonSampleDos sin4 = SingletonSampleDos.getInstance();
        //        SingletonSampleDos sin5 = SingletonSampleDos.getInstance();
        //        SingletonSampleDos sin6 = SingletonSampleDos.getInstance();
        //        
        //        
        //        System.out.println(sin);
        //        System.out.println(sin2);
        //        System.out.println(sin3);
        //        System.out.println(sin4);
        //        System.out.println(sin5);
        //        System.out.println(sin6);
        ConexionDB con = ConexionDB.getInstance();
        String sql = "INSERT INTO EMPLEADOS (CLAVE. NOMBRE, DIRECCION, TELEFONO) VALUES"
                + "('41', 'Gabriel', 'Av 3333', '77777')";
        boolean res = con.execute(sql);
        if (res) {
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.SEVERE, "Se guardo");
        } else {
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.SEVERE, "no se guardo");

        }

    }
}
