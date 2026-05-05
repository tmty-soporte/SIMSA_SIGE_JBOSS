package com.tecmty.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class XML {
    
    private static Log log = 
        LogFactory.getLog(XML.class);

    private String _name;
    private String _newName;
    private String _contenido;
    
    public XML(String name, String contenido) {
        this._contenido = contenido;
        this._name = name;
    }
    
    public XML(String name) {
        this._contenido = "";
        this._name = name;
    }
    
    public void setNuevoNombre(String newName){
        _newName = newName;
    }
    
    public String getContenido() {
        return _contenido;
    }

    public String getNombre() {
        return _name;
    }
    
    public String getNuevoNombre() {
        return _newName;
    }
    
    public void crearXMLAnt(String directoryPathXML) throws IOException {
        crearDirectorio(directoryPathXML);
        File archivo=new File(directoryPathXML + "/" + _name);
        log.debug("Creando Archivo: " + directoryPathXML + "/" + _name);
        log.debug("Contenido del Archivo: " + _name);
        archivo.createNewFile();
        FileWriter escribir = new FileWriter( archivo, false );
        escribir.write(_contenido);
        escribir.close();
    }
    
    public void crearXML(String directoryPathXML) throws IOException {
        crearDirectorio(directoryPathXML);
        FileOutputStream fos = new FileOutputStream( directoryPathXML + "/" + _name );
        log.debug("Creando Archivo: " + directoryPathXML + "/" + _name);
        log.debug("Contenido del Archivo: " + _name);
        OutputStreamWriter osw = new OutputStreamWriter(fos,"UTF-8");
        BufferedWriter out = new BufferedWriter (osw);
        out.write(_contenido);
        out.close();
        osw.close();
        fos.close();
    }
    
    private void crearDirectorio(String directoryPathXML) {
        log.debug("Creando Carpetas: " + directoryPathXML);
        File dir = new File(directoryPathXML);
        dir.mkdirs();
    }

    public void Renombrar(String directoryPathXML, String newName) throws IOException {
            File oldFile = new File(directoryPathXML + "/" + _name);
            //File newFile = new File(directoryPathXML + "/" + newName);
            //log.debug("Renombrando Archivo viejo: " + newFile.getName());
            log.debug("Contenido del Archivo nuevo: " + oldFile.getName());
            _name=newName;
            FileReader fr = new FileReader (oldFile);
            BufferedReader br = new BufferedReader(fr);
            String linea;
            while((linea=br.readLine())!=null)
                _contenido += linea+'\r'+'\n';
            crearXML(directoryPathXML);
            br.close();
            fr.close();
            oldFile.delete();
        }
        
    public void Renombrar(String directoryPathXML) throws IOException {
        Renombrar(directoryPathXML,_newName);
    }
    
    public static void main(String[] args){
        /*String sXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
        "<cfdi:Comprobante xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xmlns:implocal=\"http://www.sat.gob.mx/implocal\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv32.xsd http://www.sat.gob.mx/implocal http://www.sat.gob.mx/sitio_internet/cfd/implocal/implocal.xsd\" version=\"3.2\" serie=\"GNM\" folio=\"3255651\" fecha=\"2013-12-21T10:37:14\" certificado=\"MIIEYTCCA0mgAwIBAgIUMjAwMDEwMDAwMDAyMDAwMDE0MjgwDQYJKoZIhvcNAQEFBQAwggFcMRowGAYDVQQDDBFBLkMuIDIgZGUgcHJ1ZWJhczEvMC0GA1UECgwmU2VydmljaW8gZGUgQWRtaW5pc3RyYWNpw7NuIFRyaWJ1dGFyaWExODA2BgNVBAsML0FkbWluaXN0cmFjacOzbiBkZSBTZWd1cmlkYWQgZGUgbGEgSW5mb3JtYWNpw7NuMSkwJwYJKoZIhvcNAQkBFhphc2lzbmV0QHBydWViYXMuc2F0LmdvYi5teDEmMCQGA1UECQwdQXYuIEhpZGFsZ28gNzcsIENvbC4gR3VlcnJlcm8xDjAMBgNVBBEMBTA2MzAwMQswCQYDVQQGEwJNWDEZMBcGA1UECAwQRGlzdHJpdG8gRmVkZXJhbDESMBAGA1UEBwwJQ295b2Fjw6FuMTQwMgYJKoZIhvcNAQkCDCVSZXNwb25zYWJsZTogQXJhY2VsaSBHYW5kYXJhIEJhdXRpc3RhMB4XDTEzMDUwNzE2MDEyOVoXDTE3MDUwNzE2MDEyOVowgdsxKTAnBgNVBAMTIEFDQ0VNIFNFUlZJQ0lPUyBFTVBSRVNBUklBTEVTIFNDMSkwJwYDVQQpEyBBQ0NFTSBTRVJWSUNJT1MgRU1QUkVTQVJJQUxFUyBTQzEpMCcGA1UEChMgQUNDRU0gU0VSVklDSU9TIEVNUFJFU0FSSUFMRVMgU0MxJTAjBgNVBC0THEFBQTAxMDEwMUFBQSAvIEhFR1Q3NjEwMDM0UzIxHjAcBgNVBAUTFSAvIEhFR1Q3NjEwMDNNREZOU1IwODERMA8GA1UECxMIcHJvZHVjdG8wgZ8wDQYJKoZIhvcNAQEBBQADgY0AMIGJAoGBAKS/beUVy6E3aODaNuLd2S3PXaQre0tGxmYTeUxa55x2t/7919ttgOpKF6hPF5KvlYh4ztqQqP4yEV+HjH7yy/2d/+e7t+J61jTrbdLqT3WD0+s5fCL6JOrF4hqy//EGdfvYftdGRNrZH+dAjWWml2S/hrN9aUxraS5qqO1b7btlAgMBAAGjHTAbMAwGA1UdEwEB/wQCMAAwCwYDVR0PBAQDAgbAMA0GCSqGSIb3DQEBBQUAA4IBAQACPXAWZX2DuKiZVv35RS1WFKgT2ubUO9C+byfZapV6ZzYNOiA4KmpkqHU/bkZHqKjR+R59hoYhVdn+ClUIliZf2ChHh8s0a0vBRNJ3IHfA1akWdzocYZLXjz3m0Er31BY+uS3qWUtPsONGVDyZL6IUBBUlFoecQhP9AO39er8zIbeU2b0MMBJxCt4vbDKFvT9i3V0Puoo+kmmkf15D2rBGR+drd8H8Yg8TDGFKf2zKmRsgT7nIeou6WpfYp570WIvLJQY+fsMp334D05Up5ykYSAxUGa30RdUzA4rxN5hT+W9whWVGD88TD33Nw55uNRUcRO3ZUVHmdWRG+GjhlfsD\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" sello=\"WchCQaF2mDHo0JZT5fYjzIaUa9Lg/ipX6QyjQ+J0ZIe/iU0Wdj1fvyZO54mXU1ganknqWaD5iWYlpEiU5gD97mBLufb3O5Nm484TB1yThrIApo5w61sK+hKv2UbmKq0SFrlingAKyILZYzmugyB7IBNjAflQuKIQC/TOqtvnRHI=\"  subTotal=\"62293.81\" total=\"72260.82\" metodoDePago=\"NO IDENTIFICADO\"  tipoDeComprobante=\"ingreso\" LugarExpedicion=\"HERMOSILLO, SONORA\" noCertificado=\"20001000000200001428\" >\n" +
        "  <cfdi:Emisor rfc=\"AAA010101AAA\" nombre=\"GAS NATURAL DEL NOROESTE S.A. DE C.V.\">\n" +
        "    <cfdi:DomicilioFiscal calle=\"BLVD. ANTONIO QUIROGA\" noExterior=\"100\" colonia=\"EL LLANO\" municipio=\"HERMOSILLO\" estado=\"SONORA\" pais=\"MÉXICO\" codigoPostal=\"83210\"/>\n" +
        "    <cfdi:RegimenFiscal  Regimen=\"GENERAL DE LEY PERSONA MORAL\"/>\n" +
        "  </cfdi:Emisor>\n" +
        "  <cfdi:Receptor rfc=\"FAS800325G62\" nombre=\"Aguilar Nava Miguel\">\n" +
        "    <cfdi:Domicilio calle=\"DE LA PLATA\" noExterior=\"S/N\" colonia=\"PARQUE INDUSTRIAL\" municipio=\"HERMOSILLO\" estado=\"SONORA\" pais=\"MÉXICO\"/>\n" +
        "  </cfdi:Receptor>\n" +
        "  <cfdi:Conceptos>\n" +
        "    <cfdi:Concepto unidad=\"GIGAJOULE\" cantidad=\"558.6846\" descripcion=\"GAS NATURAL\" valorUnitario=\"75.45\" importe=\"42152.75\"/>\n" +
        "    <cfdi:Concepto unidad=\"NO APLICA\" cantidad=\"558.6846\" descripcion=\"DISTRIBUCION CON COMERCIALIZACION\" valorUnitario=\"33.73\" importe=\"18844.43\"/>\n" +
        "    <cfdi:Concepto unidad=\"NO APLICA\" cantidad=\"1\" descripcion=\"SERVICIO MENSUAL\" valorUnitario=\"964.39\" importe=\"964.39\"/>\n" +
        "    <cfdi:Concepto unidad=\"NO APLICA\" cantidad=\"1\" descripcion=\"RECARGOS\" valorUnitario=\"332.24\" importe=\"332.24\"/>\n" +
        "</cfdi:Conceptos>\n" +
        "  <cfdi:Impuestos totalImpuestosTrasladados=\"9967.01\">\n" +
        "    <cfdi:Traslados>\n" +
        "      <cfdi:Traslado impuesto=\"IVA\" tasa=\"16.00\" importe=\"9967.01\"/>\n" +
        "    </cfdi:Traslados>\n" +
        "  </cfdi:Impuestos>\n" +
        "<cfdi:Complemento><tfd:TimbreFiscalDigital xmlns:tfd=\"http://www.sat.gob.mx/TimbreFiscalDigital\" xsi:schemaLocation=\"http://www.sat.gob.mx/TimbreFiscalDigital http://www.sat.gob.mx/sitio_internet/TimbreFiscalDigital/TimbreFiscalDigital.xsd\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" version=\"1.0\" UUID=\"00A9E7DA-2B6A-E341-8A93-AF68BD2AFDC9\" FechaTimbrado=\"2013-12-21T10:37:14\" selloCFD=\"WchCQaF2mDHo0JZT5fYjzIaUa9Lg/ipX6QyjQ+J0ZIe/iU0Wdj1fvyZO54mXU1ganknqWaD5iWYlpEiU5gD97mBLufb3O5Nm484TB1yThrIApo5w61sK+hKv2UbmKq0SFrlingAKyILZYzmugyB7IBNjAflQuKIQC/TOqtvnRHI=\" noCertificadoSAT=\"20001000000100004047\" selloSAT=\"iYZ2biFRPfd/WoMY7g2Uegz10iyKE4BY7WDWFuha1CgIETUZDqsHV0GoECknPlxhAt/dYW23rVXLSHO6rabmE2zAbcE0D468MJvGFy0Nj/ExE2oknS7BTFMxtzAu1+8SB+ZHpgo8nVrdhs5Op2vuz9vg8OFjsTyHH96ziApTf78=\" />\n" +
        "</cfdi:Complemento></cfdi:Comprobante>";
        String sPath = "C:\\sigg\\facturas\\2013\\11\\13\\1\\test.xml";

        try {
            FileOutputStream fos = new FileOutputStream(sPath);
            OutputStreamWriter osw = new OutputStreamWriter(fos,"UTF-8");
            BufferedWriter out = new BufferedWriter (osw);
            out.write(sXML);
            out.close();
            osw.close();
            fos.close();
        } catch (IOException e) {
             System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Fin");*/
        try {
        XML xm=new XML("SIGG_20131221_000000390040_023110.xml");
            xm.Renombrar("/sigg/creditNotesXML/cuenta/2013/12","SIGG_20131221_000000390040_023110_C.xml");
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }
}
