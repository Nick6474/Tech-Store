package modelo;

import java.util.HashMap;
import java.util.Map;

public class EditorPermisos {
    
    private static final Map<String, Usuario> usuarios;
    
    static {
        usuarios = new HashMap<>();
  
        usuarios.put("admin", new Usuario("admin", "1234", "ADMIN")); 

        usuarios.put("vendedor", new Usuario("vendedor", "4321", "VENDEDOR"));
    }
    
    public static Usuario verificarCredenciales(String user, String pass) {
        Usuario usuario = usuarios.get(user);
        
        if (usuario != null && usuario.getPassword().equals(pass)) {
            return usuario;
        }
        return null;
    }
}