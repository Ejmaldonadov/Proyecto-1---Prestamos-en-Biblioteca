package lfa_2025s2_equipo9;

import java.util.Scanner;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

class LeeArchivo //la clase que leeara los archivos, verificara cada caracter
{
    //USUARIOS
    public static List<Usuario> cargarUsuarios(String rutaArchivo) 
    {
        List<Usuario> usuarios = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) 
        {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) 
            {
                numLinea++;

                boolean caracteresValidos = true;//validar caracteres permitidos
                for (int i = 0; i < linea.length(); i++) 
                {
                    char c = linea.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != ',' && c != ' ') 
                    {
                        System.out.println("Error en linea " + numLinea +", posicion " + (i + 1) + ": caracter invalido '" + c + "'"); 
                        caracteresValidos = false;
                    }
                }
                if (!caracteresValidos) continue;

                String[] partes = linea.split(",");//valida que este separado por ,
                if (partes.length != 2) 
                {
                    System.out.println("Error en linea " + numLinea + ": formato incorrecto");
                    continue;
                }

                try {
                    int idUsuario = Integer.parseInt(partes[0].trim());
                    String nombreUsuario = partes[1].trim();
                    usuarios.add(new Usuario(idUsuario, nombreUsuario));
                } catch (Exception e) 
                {
                    System.out.println("Error en linea " + numLinea + ": " + e.getMessage());
                }
            }
        } catch (IOException e) 
        {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
        return usuarios;
    }

    //LIBROS
    public static List<Libro> cargarLibros(String rutaArchivo)
    {
        List<Libro> libros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo)))
        {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) 
            {
                numLinea++;
                boolean caracteresValidos = true;
                for (int i = 0; i < linea.length(); i++) 
                {
                    char c = linea.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != ',' && c != ' ') 
                    {
                        System.out.println("Error en linea " + numLinea + ", posicion " + (i + 1) + ": caracter invalido '" + c + "'");
                        caracteresValidos = false;
                    }
                }
                if (!caracteresValidos) continue;
                String[] partes = linea.split(",");
                if (partes.length != 2) 
                {
                    System.out.println("Error en linea " + numLinea +": formato incorrecto");
                    continue;
                }
                try {
                    String idLibro = partes[0].trim();
                    if (!idLibro.startsWith("LIB")) 
                    {
                        System.out.println("Error en linea " + numLinea +": idLibro debe empezar con 'LIB'");
                        continue;
                    }
                    String tituloLibro = partes[1].trim();
                    libros.add(new Libro(idLibro, tituloLibro));
                } catch (Exception e) {
                    System.out.println("Error en linea " + numLinea + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
        return libros;
    }

    //PRESTAMOS
   public static List<Prestamo> cargarPrestamos(String rutaArchivo) 
   {
        List<Prestamo> prestamos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) 
        {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                boolean caracteresValidos = true;
                for (int i = 0; i < linea.length(); i++) 
                {
                    char c = linea.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != ',' && c != '-' && c != ' ') 
                    {
                        System.out.println("Error en linea " + numLinea + ", posicion " + (i + 1) + ": caracter invalido '" + c + "'");
                        caracteresValidos = false;
                    }
                }
                if (!caracteresValidos) continue;
                String[] partes = linea.split(",");
                if (partes.length < 6) 
                {
                    System.out.println("Error en linea " + numLinea + ": formato incorrecto, faltan campos");
                    continue;
                }

                try {
                    int idUsuario = Integer.parseInt(partes[0].trim());
                    String nombreUsuario = partes[1].trim();
                    String idLibro = partes[2].trim();
                    if (!idLibro.startsWith("LIB"))
                    {
                        System.out.println("Error en linea " + numLinea + ": idLibro debe empezar con 'LIB'");
                        continue;
                    }
                    String tituloLibro = partes[3].trim();
                    LocalDate fechaPrestamo = LocalDate.parse(partes[4].trim());
                    LocalDate fechaDevolucion = partes[5].trim().isEmpty() ? null : LocalDate.parse(partes[5].trim());

                    Usuario usuario = new Usuario(idUsuario, nombreUsuario);
                    Libro libro = new Libro(idLibro, tituloLibro);
                    prestamos.add(new Prestamo(usuario, libro, fechaPrestamo, fechaDevolucion));
                } catch (Exception e) 
                {
                    System.out.println("Error en linea " + numLinea + ": " + e.getMessage());
                }
            }
        } catch (IOException e) 
        {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
        return prestamos;
    }
}
//clases
class Usuario 
{
    int idUsuario;
    String nombre;

    public Usuario(int idUsuario, String nombre) 
    {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
    }
}
class Libro 
{
    String idLibro; 
    String titulo;

    public Libro(String idLibro, String titulo) 
    {
        this.idLibro = idLibro;
        this.titulo = titulo;
    }
}
class Prestamo 
{
    Usuario usuario;
    Libro libro;
    LocalDate fechaPrestamo;
    LocalDate fechaDevolucion;

    public Prestamo(Usuario usuario, Libro libro, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override//sobreescribe el prestamo
    public String toString() 
    {
        return usuario.nombre + ": " + libro.titulo + " [" + fechaPrestamo + " - " + (fechaDevolucion != null ? fechaDevolucion : "No devuelto") + "]";
    }
}

class Biblioteca //clase principal
{
    List<Usuario> usuarios = new ArrayList<>();
    List<Libro> libros = new ArrayList<>();
    List<Prestamo> prestamos = new ArrayList<>();

    public void cargarUsuarios(String archivo) 
    {
        this.usuarios = LeeArchivo.cargarUsuarios(archivo);
        System.out.println("Se cargaron " + usuarios.size() + " usuarios."); //cantidad en lista
    }


    public void cargarLibros(String archivo) 
    {
        this.libros = LeeArchivo.cargarLibros(archivo);
        System.out.println("Se cargaron " + libros.size() + " libros.");
    }

    public void cargarPrestamos(String archivo) 
    {
        this.prestamos = LeeArchivo.cargarPrestamos(archivo);
        System.out.println("\nSe cargaron " + prestamos.size() + " prestamos.");
    }

    public void HistorialPrestamos() 
    {
        System.out.println("\nHistorial de Prestamos");
        for (Prestamo p : prestamos) 
        {
            System.out.println(p);
        }
    }
    public void UsuariosUnicos() 
    {
        System.out.println("\nUsuarios Unicos");
        for (Usuario u : usuarios) {
            System.out.println(u.idUsuario + " - " + u.nombre);
        }
    }

    public void LibrosPrestados() {
        System.out.println("\nLibros Prestados");
        for (Libro l : libros) {
            System.out.println(l.idLibro + " - " + l.titulo);
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\nEstadisticas");
        
        int totalPrestamos = prestamos.size();
    
    //contador ocurrencias por id libro
    Map<String, Integer> conteoLibros = new HashMap<>();
    for (Prestamo p : prestamos) {
        String idLibro = p.libro.idLibro;
        conteoLibros.put(idLibro, conteoLibros.getOrDefault(idLibro, 0) + 1);
    }
    String libroMasPrestado = conteoLibros.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(entry -> entry.getKey() + " (" + entry.getValue() + " veces)")
        .orElse("N/A");
    
    //contador por id usuario
    Map<Integer, Integer> conteoUsuarios = new HashMap<>();
    for (Prestamo p : prestamos) {
        int idUsuario = p.usuario.idUsuario;
        conteoUsuarios.put(idUsuario, conteoUsuarios.getOrDefault(idUsuario, 0) + 1);
    }
    String usuarioMasActivo = conteoUsuarios.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(entry -> entry.getKey() + " (" + entry.getValue() + " prestamos)")
        .orElse("N/A");
    
    // Total de usuarios unicos
    long totalUsuariosUnicos = usuarios.stream().map(u -> u.idUsuario).distinct().count();
    
    // Mostrar resultados
    System.out.println("Total prestamos: " + totalPrestamos);
    System.out.println("Libro mas prestado: " + libroMasPrestado);
    System.out.println("Usuario mas activo: " + usuarioMasActivo);
    System.out.println("Total usuarios unicos: " + totalUsuariosUnicos);
    }

    public void PrestamosVencidos() {
    System.out.println("\nPrestamos Vencidos");
    LocalDate hoy = LocalDate.now();
    
    for (Prestamo p : prestamos) {
        if (p.fechaDevolucion == null) {
            
            if (p.fechaPrestamo.plusDays(15).isBefore(hoy)) { 
                System.out.println(p.usuario.nombre + " - " + p.libro.titulo + " (Vencido desde: " + p.fechaPrestamo.plusDays(15) + ")");
            }
        } else if (p.fechaDevolucion.isBefore(hoy)) {
            System.out.println(p.usuario.nombre + " - " + p.libro.titulo + " (Devolucion esperada: " + p.fechaDevolucion + ")");
        }
    }
}
    
    public void ExportarHTML() {
        System.out.println("\nExportando a HTML");
        
        try {
            
            FileWriter writer = new FileWriter("historial_prestamos.html");
            writer.write("<html><body>");
            writer.write("<h1>Historial de Prestamos</h1>");
            writer.write("<table border='1'>");
            writer.write("<tr><th>Usuario</th><th>Libro</th><th>Fecha Prestamo</th><th>Fecha Devolucion</th></tr>");
            for (Prestamo p : prestamos) {
                writer.write("<tr>");
                writer.write("<td>" + p.usuario.nombre + "</td>");
                writer.write("<td>" + p.libro.titulo + "</td>");
                writer.write("<td>" + p.fechaPrestamo + "</td>");
                writer.write("<td>" + (p.fechaDevolucion != null ? p.fechaDevolucion : "No devuelto") + "</td>");
                writer.write("</tr>");
            }
            writer.write("</table></body></html>");
            writer.close();

            
            writer = new FileWriter("listado_usuarios.html");
            writer.write("<html><body>");
            writer.write("<h1>Listado de Usuarios</h1>");
            writer.write("<table border='1'>");
            writer.write("<tr><th>ID</th><th>Nombre</th></tr>");
            for (Usuario u : usuarios) {
                writer.write("<tr>");
                writer.write("<td>" + u.idUsuario + "</td>");
                writer.write("<td>" + u.nombre + "</td>");
                writer.write("</tr>");
            }
            writer.write("</table></body></html>");
            writer.close();

            
            writer = new FileWriter("listado_libros.html");
            writer.write("<html><body>");
            writer.write("<h1>Listado de Libros</h1>");
            writer.write("<table border='1'>");
            writer.write("<tr><th>ID</th><th>Titulo</th></tr>");
            for (Libro l : libros) {
                writer.write("<tr>");
                writer.write("<td>" + l.idLibro + "</td>");
                writer.write("<td>" + l.titulo + "</td>");
                writer.write("</tr>");
            }
            writer.write("</table></body></html>");
            writer.close();

            
            writer = new FileWriter("estadisticas.html");
            writer.write("<html><body>");
            writer.write("<h1>Estadisticas</h1>");
            
            int totalPrestamos = prestamos.size();
            Map<String, Integer> conteoLibros = new HashMap<>();
            for (Prestamo p : prestamos) {
                String idLibro = p.libro.idLibro;
                conteoLibros.put(idLibro, conteoLibros.getOrDefault(idLibro, 0) + 1);
            }
            String libroMasPrestado = conteoLibros.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " (" + entry.getValue() + " veces)")
                .orElse("N/A");
            
            Map<Integer, Integer> conteoUsuarios = new HashMap<>();
            for (Prestamo p : prestamos) {
                int idUsuario = p.usuario.idUsuario;
                conteoUsuarios.put(idUsuario, conteoUsuarios.getOrDefault(idUsuario, 0) + 1);
            }
            String usuarioMasActivo = conteoUsuarios.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " (" + entry.getValue() + " prestamos)")
                .orElse("N/A");
            
            long totalUsuariosUnicos = usuarios.stream().map(u -> u.idUsuario).distinct().count();
            
            writer.write("<p>Total prestamos: " + totalPrestamos + "</p>");
            writer.write("<p>Libro mas prestado: " + libroMasPrestado + "</p>");
            writer.write("<p>Usuario mas activo: " + usuarioMasActivo + "</p>");
            writer.write("<p>Total usuarios unicos: " + totalUsuariosUnicos + "</p>");
            writer.write("</body></html>");
            writer.close();

            
            writer = new FileWriter("prestamos_vencidos.html");
            writer.write("<html><body>");
            writer.write("<h1>Prestamos Vencidos</h1>");
            writer.write("<table border='1'>");
            writer.write("<tr><th>Usuario</th><th>Libro</th><th>Estado</th></tr>");
            
            LocalDate hoy = LocalDate.now();
            for (Prestamo p : prestamos) {
                if (p.fechaDevolucion == null) {
                    if (p.fechaPrestamo.plusDays(15).isBefore(hoy)) {
                        writer.write("<tr>");
                        writer.write("<td>" + p.usuario.nombre + "</td>");
                        writer.write("<td>" + p.libro.titulo + "</td>");
                        writer.write("<td>Vencido desde: " + p.fechaPrestamo.plusDays(15) + "</td>");
                        writer.write("</tr>");
                    }
                } else if (p.fechaDevolucion.isBefore(hoy)) {
                    writer.write("<tr>");
                    writer.write("<td>" + p.usuario.nombre + "</td>");
                    writer.write("<td>" + p.libro.titulo + "</td>");
                    writer.write("<td>Devolucion esperada: " + p.fechaDevolucion + "</td>");
                    writer.write("</tr>");
                }
            }
            writer.write("</table></body></html>");
            writer.close();

            System.out.println("Archivos HTML exportados correctamente");

        } catch (IOException e) {
            System.out.println("Error al exportar HTML: " + e.getMessage());
        }
    }
}
    
public class LFA_2025S2_Equipo9
{
    public static void main(String[] args) 
    {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        String archivoU = "";
        String archivoL = "";
        String archivoP = "";

        int ope;
      
        do {
            System.out.println("Menu Principal");
            System.out.println("1. Cargar usuarios");
            System.out.println("2. Cargar libros");
            System.out.println("3. Cargar prestamos");
            System.out.println("4. Mostrar historial de prestamos");
            System.out.println("5. Mostrar listado de usuarios");
            System.out.println("6. Mostrar listado de libros prestados");
            System.out.println("7. Mostrar estadisticas");
            System.out.println("8. Mostrar prestamos vencidos");
            System.out.println("9. Exportar reportes a HTML");
            System.out.println("10. Salir");
            System.out.print("Opcion: ");
            ope = sc.nextInt();

            switch (ope)
            {
                case 1 -> 
                {
                    System.out.print("Ingrese el nombre y extension del archivo de usuarios: ");
                    sc.nextLine(); // para limpiar el buffer del enter previo
                    archivoU = sc.nextLine();
                    biblioteca.cargarUsuarios(archivoU);
                }
                case 2 -> 
                {
                    System.out.print("Ingrese el nombre y extension del archivo de libros: ");
                    sc.nextLine(); 
                    archivoL = sc.nextLine();
                    biblioteca.cargarLibros(archivoL);
                }
                case 3 -> 
                {
                    System.out.print("Ingrese el nombre y extension del archivo de préstamos: ");
                    sc.nextLine(); 
                    archivoP = sc.nextLine();
                    biblioteca.cargarPrestamos(archivoP);
                }

                case 4 -> biblioteca.HistorialPrestamos();
                case 5 -> biblioteca.UsuariosUnicos();
                case 6 -> biblioteca.LibrosPrestados();
                case 7 -> biblioteca.mostrarEstadisticas();
                case 8 -> biblioteca.PrestamosVencidos();
                case 9 -> biblioteca.ExportarHTML();
                case 10 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida. Intente de nuevo.");
            }
        } while (ope != 10);

        sc.close();
    }
}
