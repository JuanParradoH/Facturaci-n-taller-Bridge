package cliente;

import abstraccion.*;
import formato.*;
import canal.*;
import firma.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("--- Combinacion 1 ---");
        Comprobante c1 = new FacturaVenta(new ExportadorXML(), new EnvioCorreo(), new FirmaLocal());
        c1.procesar();

        System.out.println("\n--- Combinacion 2 ---");
        Comprobante c2 = new NotaCredito(new ExportadorPDF(), new EnvioWhatsApp(), new FirmaEnNube());
        c2.procesar();

        System.out.println("\n--- Combinacion 3 ---");
        Comprobante c3 = new NotaDebito(new ExportadorJSON(), new EnvioPortalWeb(), new FirmaHSM());
        c3.procesar();

        System.out.println("\n--- Combinacion 4 ---");
        Comprobante c4 = new ComprobanteRetencion(new ExportadorPDF(), new EnvioCorreo(), new FirmaEnNube());
        c4.procesar();

        System.out.println("\n--- Combinacion 5 (Extension EDI) ---");
        Comprobante c5 = new FacturaVenta(new ExportadorEDI(), new EnvioPortalWeb(), new FirmaHSM());
        c5.procesar();
    }
}
