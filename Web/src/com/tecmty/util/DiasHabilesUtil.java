package com.tecmty.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


public class DiasHabilesUtil {
    /* Formateadores de fechas */
    public static SimpleDateFormat formatOracle = 
        new SimpleDateFormat("dd-MM-yyyy");

    public static SimpleDateFormat formatFecha_0 = 
        new SimpleDateFormat("dd-MMMM-yyyy", new java.util.Locale("es", "MX"));

    public static SimpleDateFormat formatFecha_1 = 
        new SimpleDateFormat("dd-MM-yyyy", new java.util.Locale("es", "MX"));

    public static SimpleDateFormat formatFecha_2 = 
        new SimpleDateFormat("dd-MMMM-yyyy hh:mm:ss", 
                             new java.util.Locale("es", "MX"));

    public static SimpleDateFormat formatFecha_3 = 
        new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", 
                             new java.util.Locale("es", "MX"));

    public static SimpleDateFormat formatFecha_4 = 
        new SimpleDateFormat("dd/MM/yyyy", new java.util.Locale("es", "MX"));

    public static SimpleDateFormat formatoFecha_Predefinido = formatFecha_4;


    private Locale _currentLocale;

    /** Creates a new instance of DiasHabiles */
    public DiasHabilesUtil() {
        _currentLocale = new Locale("es", "MX");
        SimpleDateFormat dfFormat = 
            new SimpleDateFormat("dd/MM/yyyy", _currentLocale);
    }


    public int normalizaDiasHabiles(String FechaIni, int Dias) {
        int countd = 0;
        int contapasadas = 0;
        int iYear = Integer.parseInt(FechaIni.substring(6, 10));
        int iMonth = Integer.parseInt(FechaIni.substring(3, 5));
        int iDay = Integer.parseInt(FechaIni.substring(0, 2));
        Calendar cldInicio = Calendar.getInstance(_currentLocale);
        cldInicio.setFirstDayOfWeek(cldInicio.MONDAY);
        //declaro variables para la obtencion del dia de la semana
        int iDiaSemana = 0;
        //hacemos el recorrido de todos los dias quitando los sabados y domingos
        while (Dias >= countd) {
            contapasadas++;
            cldInicio.set(iYear, iMonth - 1, iDay);
            iDiaSemana = cldInicio.get(cldInicio.DAY_OF_WEEK);
            if (!(iDiaSemana == 1 || iDiaSemana == 7))
                countd++; // se le suma uno al contador del while
            iDay--; //se le resta uno al dia para recorrerlo no importa el numero quesea en la semana      

        }
        return contapasadas - 1;
    }
    /*Metodo que recupera la fecha habil rest
      *@ param FechaIn
      *            La fecha de entrada para calcular la fecha habil
      *@ param Dias
      *            Numero de dias habiles a restar
      *
      *@ return fecha en formato dd/mm/yyyy
      */

    public String FechHabil(String FechaIn, int DiasHabiles) {
        int TotalDiasNormales = 0;
        TotalDiasNormales = 
                normalizaDiasHabiles(FechaIn, DiasHabiles); //numero de dias normalizado
        int iYear = Integer.parseInt(FechaIn.substring(6, 10));
        int iMonth = Integer.parseInt(FechaIn.substring(3, 5));
        int iDay = Integer.parseInt(FechaIn.substring(0, 2));
        Calendar cldInicio = Calendar.getInstance(_currentLocale);
        cldInicio.setFirstDayOfWeek(cldInicio.MONDAY);
        cldInicio.set(iYear, iMonth - 1, iDay);

        Calendar cldFin = Calendar.getInstance(_currentLocale);
        cldFin.setFirstDayOfWeek(cldFin.MONDAY);
        cldFin.set(iYear, iMonth - 1, iDay);

        cldFin.add(cldFin.DATE, -TotalDiasNormales);

        DateFormat df = 
            DateFormat.getDateInstance(DateFormat.MEDIUM, _currentLocale);
        Date d = cldFin.getTime();
        return df.format(d);

    }

    public static void main(String[] args) {
        String fechainicial = "26/05/2008";
        DiasHabilesUtil da = new DiasHabilesUtil();
        String FechaHabil = da.FechHabil(fechainicial, 1);
        System.out.println("Fecha Final Habil=" + FechaHabil);
    }

}
