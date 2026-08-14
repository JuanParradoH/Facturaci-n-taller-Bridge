package abstraccion;

import formato.ExportadorFormato;
import canal.CanalEnvio;
import firma.ProveedorFirma;

public class NotaDebito extends Comprobante{
    public NotaDebito(ExportadorFormato exportador, CanalEnvio canal, ProveedorFirma firma){
        super(exportador, canal, firma);
    }
    
    @Override
    protected String  construirContenido(){
        return "Nota Debito #ND-001 - Valor: 25000";
    }
    
    
}
