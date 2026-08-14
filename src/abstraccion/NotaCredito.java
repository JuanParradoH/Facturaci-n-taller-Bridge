package abstraccion;

import formato.ExportadorFormato;
import canal.CanalEnvio;
import firma.ProveedorFirma;

public class NotaCredito extends Comprobante{
    public NotaCredito(ExportadorFormato exportador, CanalEnvio canal, ProveedorFirma firma){
        super(exportador, canal, firma);
    }
    
    @Override
    protected String  construirContenido(){
        return "Nota credito #NC-001 - Valor: 25000";
    }
    
    
}
