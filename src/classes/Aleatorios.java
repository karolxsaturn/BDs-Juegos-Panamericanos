/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.util.Random;
import javax.swing.JComboBox;

/**
 *
 * @author Andre
 */
public class Aleatorios {

    private final Random rdm = new Random();

    private final int añoActual = 2026;
    private final int añoJuegos = 2027;

    public final String[] subregiones = {"Norteamérica", "Centroamérica", "Caribe", "Sudamérica"};
    public final String[] tiposDeporte = {"Individual", "Equipo"};
    public final String[] sexos = {"M", "F"};
    public final String[] nivelesCert = {"Nacional", "Continental", "Internacional"};
    public final String[] nivelesAcceso = {"Villa", "Sedes", "Todas las zonas"};
    public final String[] categorias = {"Varonil", "Femenil", "Mixto"};
    public final String[] fases = {"Eliminatoria", "Semifinal", "Final"};
    public final String[] medallas = {"Oro", "Plata", "Bronce"};

    public final String[][] paises = {
        {"Antigua y Barbuda", "ATG", "Caribe", "antiguano"},
        {"Argentina", "ARG", "Sudamérica", "argentino"},
        {"Aruba", "ABW", "Caribe", "arubeño"},
        {"Bahamas", "BHS", "Caribe", "bahameño"},
        {"Barbados", "BRB", "Caribe", "barbadense"},
        {"Belice", "BLZ", "Centroamérica", "beliceño"},
        {"Bolivia", "BOL", "Sudamérica", "boliviano"},
        {"Brasil", "BRA", "Sudamérica", "brasileño"},
        {"Canadá", "CAN", "Norteamérica", "canadiense"},
        {"Chile", "CHL", "Sudamérica", "chileno"},
        {"Colombia", "COL", "Sudamérica", "colombiano"},
        {"Costa Rica", "CRI", "Centroamérica", "costarricense"},
        {"Cuba", "CUB", "Caribe", "cubano"},
        {"Dominica", "DMA", "Caribe", "dominiqués"},
        {"Ecuador", "ECU", "Sudamérica", "ecuatoriano"},
        {"El Salvador", "SLV", "Centroamérica", "salvadoreño"},
        {"Estados Unidos", "USA", "Norteamérica", "estadounidense"},
        {"Granada", "GRD", "Caribe", "granadino"},
        {"Guatemala", "GTM", "Centroamérica", "guatemalteco"},
        {"Guyana", "GUY", "Sudamérica", "guyanés"},
        {"Haití", "HTI", "Caribe", "haitiano"},
        {"Honduras", "HND", "Centroamérica", "hondureño"},
        {"Jamaica", "JAM", "Caribe", "jamaiquino"},
        {"México", "MEX", "Norteamérica", "mexicano"},
        {"Nicaragua", "NIC", "Centroamérica", "nicaragüense"},
        {"Panamá", "PAN", "Centroamérica", "panameño"},
        {"Paraguay", "PRY", "Sudamérica", "paraguayo"},
        {"Perú", "PER", "Sudamérica", "peruano"},
        {"Puerto Rico", "PRI", "Caribe", "puertorriqueño"},
        {"República Dominicana", "DOM", "Caribe", "dominicano"},
        {"San Cristóbal y Nieves", "KNA", "Caribe", "sancristobaleño"},
        {"Santa Lucía", "LCA", "Caribe", "santalucense"},
        {"San Vicente y las Granadinas", "VCT", "Caribe", "sanvicentino"},
        {"Surinam", "SUR", "Sudamérica", "surinamés"},
        {"Trinidad y Tobago", "TTO", "Caribe", "trinitense"},
        {"Uruguay", "URY", "Sudamérica", "uruguayo"},
        {"Venezuela", "VEN", "Sudamérica", "venezolano"}
    };

    private final String[][] deportes = {
        {"Atletismo", "Individual", "Pruebas de pista y campo: carreras, saltos y lanzamientos."},
        {"Natación", "Individual", "Pruebas de velocidad y resistencia en alberca en distintos estilos."},
        {"Gimnasia artística", "Individual", "Rutinas de piso, barras, anillos y caballo con arco evaluadas por jueces."},
        {"Judo", "Individual", "Arte marcial de combate cuerpo a cuerpo por categorías de peso."},
        {"Taekwondo", "Individual", "Arte marcial coreano de combate basado en patadas y golpes."},
        {"Esgrima", "Individual", "Combate con espada, florete o sable en pista de competencia."},
        {"Tiro con arco", "Individual", "Disparo de flechas a un blanco a distancias reglamentarias."},
        {"Ciclismo de ruta", "Individual", "Carreras de resistencia y velocidad en carretera."},
        {"Halterofilia", "Individual", "Levantamiento de pesas en las modalidades de arranque y envión."},
        {"Boxeo", "Individual", "Combate de puños por categorías de peso en rounds."},
        {"Clavados", "Individual", "Saltos acrobáticos desde plataforma y trampolín evaluados por jueces."},
        {"Tenis", "Individual", "Deporte de raqueta en cancha dividida por una red."},
        {"Futbol", "Equipo", "Dos equipos de once jugadores compiten por anotar goles."},
        {"Baloncesto", "Equipo", "Dos equipos anotan encestando el balón en la canasta rival."},
        {"Voleibol", "Equipo", "Dos equipos pasan el balón sobre la red sin dejarlo caer."},
        {"Balonmano", "Equipo", "Dos equipos lanzan el balón con la mano hacia la portería rival."},
        {"Waterpolo", "Equipo", "Deporte acuático de equipos que buscan anotar goles en la alberca."},
        {"Hockey sobre pasto", "Equipo", "Dos equipos golpean una pelota con un palo sobre césped."},
        {"Rugby 7", "Equipo", "Versión de siete jugadores del rugby con partidos cortos."},
        {"Béisbol", "Equipo", "Dos equipos alternan bateo y defensa en entradas sobre un diamante."},
        {"Softbol", "Equipo", "Variante del béisbol con pelota más grande y lanzamiento por abajo."}
    };

    private final String[][] pruebas = {
        {"100 metros planos", "Segundos"},
        {"400 metros con vallas", "Segundos"},
        {"200 metros libres", "Segundos"},
        {"Salto de longitud", "Metros"},
        {"Salto de altura", "Metros"},
        {"Lanzamiento de jabalina", "Metros"},
        {"Lanzamiento de bala", "Metros"},
        {"Maratón", "minutos"},
        {"Contrarreloj individual", "Minutos"},
        {"Levantamiento de arranque", "kg"},
        {"Rutina individual", "Puntos"},
        {"Combate individual", "Puntos"},
        {"Partido por equipos", "Puntos"}
    };

    private final String[] nombresM = {"Juan", "Carlos", "Luis", "Miguel", "José", "Andrés", "Diego",
        "Javier", "Fernando", "Ricardo", "Pedro", "Alejandro", "Daniel", "Sergio", "Mateo", "Gabriel",
        "Rafael", "Santiago", "Emilio", "Hugo"};
    private final String[] nombresF = {"María", "Ana", "Laura", "Sofía", "Carmen", "Lucía", "Valeria",
        "Camila", "Daniela", "Paula", "Isabel", "Fernanda", "Gabriela", "Andrea", "Mariana", "Natalia",
        "Renata", "Elena", "Karla", "Alejandra"};
    private final String[] apellidos = {"García", "Martínez", "López", "Hernández", "González", "Rodríguez",
        "Pérez", "Sánchez", "Ramírez", "Torres", "Flores", "Rivera", "Gómez", "Díaz", "Cruz", "Morales",
        "Reyes", "Gutiérrez", "Ortiz", "Mendoza", "Castillo", "Vargas", "Ramos", "Herrera", "Medina",
        "Aguilar", "Silva", "Rojas", "Navarro", "Salazar"};

    private final String[] ciudades = {"Lima", "Santiago", "Guadalajara", "Toronto", "Winnipeg", "Río de Janeiro",
        "Santo Domingo", "Cali", "Barranquilla", "Mayagüez", "Monterrey", "Torreón", "San Juan", "Panamá",
        "Quito", "Asunción", "Buenos Aires", "La Habana", "Kingston", "San José"};

    private final String[] tiposInstalacion = {"Estadio", "Gimnasio", "Alberca olímpica", "Velódromo",
        "Arena", "Pista de atletismo", "Centro acuático", "Campo de tiro", "Polideportivo", "Cancha techada"};
    private final String[] apodosInstalacion = {"Olímpico", "Panamericano", "Central", "Metropolitano",
        "del Bicentenario", "de la Amistad", "Nacional", "Sol y Luna", "Monumental", "de la Juventud"};
    private final String[] prefijosCalle = {"Av.", "Calle", "Blvd."};
    private final String[] nombresCalle = {"Hidalgo", "Juárez", "Reforma", "Independencia", "Morelos",
        "Libertad", "Bolívar", "San Martín", "Revolución", "Del Sol"};
    private final String[] colonias = {"Centro", "Lomas del Sol", "Jardines", "Las Flores", "Valle Verde",
        "Industrial", "San Rafael", "Residencial Norte", "Los Pinos", "Nueva Esperanza"};

    private final String[] certificacionesJuez = {"Juez Nacional", "Juez Continental", "Juez Internacional",
        "Juez Olímpico", "Árbitro Certificado Nivel 1", "Árbitro Certificado Nivel 2", "Árbitro Certificado Nivel 3"};

    private final String[] idiomas = {"Español", "Inglés", "Portugués", "Francés", "Criollo haitiano",
        "Neerlandés", "Italiano", "Alemán"};
    private final String[] servicios = {"Vestidores", "Estacionamiento", "Enfermería", "Cafetería", "Wi-Fi",
        "Sala de prensa", "Gradas techadas", "Control antidopaje", "Zona de calentamiento", "Tienda oficial",
        "Acceso para discapacitados", "Seguridad 24 horas"};
    private final String[] ladas = {"871", "818", "81", "55", "33", "442", "656", "614"};

    //METODOS AUXILIARES
    //genera un numero entero aleatorio dentro de un rango cerrado [min, max]
    public int entero(int min, int max) {
        return min + rdm.nextInt(max - min + 1);
    }

    //selecciona un elemento al azar de cualquier arreglo de Strings
    private String elegir(String[] opciones) {
        return opciones[rdm.nextInt(opciones.length)];
    }

    //formatea numeros menores a 10 agregandoles un cero a la izquierda
    private String dosDigitos(int n) {
        if (n < 10) {
            return "0" + n;
        }
        return "" + n;
    }

    //convierte un entero de centesimas a un decimal con 2 decimales
    private String conDecimales(int centesimas) {
        return (centesimas / 100) + "." + dosDigitos(centesimas % 100);
    }

    //busqueda para verificar si una cadena 'valor' ya existe en un arreglo.
    private boolean estaEn(String[] arreglo, String valor) {
        if (arreglo == null) {
            return false;
        }
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equals(valor)) {
                return true;
            }
        }
        return false;
    }

    //
    public void seleccionarAleatorio(JComboBox<String> combo) {
        seleccionarAleatorio(combo, 1);
    }

    //selecciona un indice aleatorio de un JComboBox a partir de 'primerIndice'.
    public void seleccionarAleatorio(JComboBox<String> combo, int primerIndice) {
        int n = combo.getItemCount();
        if (n > primerIndice) {
            combo.setSelectedIndex(entero(primerIndice, n - 1));
        }
    }

    //metodo puente para que los formularios puedan elegir de los arreglos constantes
    public String elegirOpcion(String[] opciones) {
        return elegir(opciones);
    }

    //construye una fecha valida en formato SQL 
    private String fechaEnAnio(int anio) {
        int mes = entero(1, 12);
        int dia = entero(1, 28);
        return anio + "-" + dosDigitos(mes) + "-" + dosDigitos(dia);
    }

    //genera una fecha de nacimiento coherente con un rango de edad
    public String fechaNacimiento(int edadMin, int edadMax) {
        int anio = añoActual - entero(edadMin, edadMax);
        return fechaEnAnio(anio);
    }

    //genera un nombre completo respetando el genero y campos opcionales
    private String[] nombreCompleto(boolean mujer) {
        String[] nombres;
        if (mujer) {
            nombres = nombresF;
        } else {
            nombres = nombresM;
        }
        String primNom = elegir(nombres);
        String segNom = "";
        if (entero(1, 100) <= 40) {
            segNom = elegir(nombres);
        }
        String primApe = elegir(apellidos);
        String segApe = "";
        if (entero(1, 100) <= 85) {
            segApe = elegir(apellidos);
        }
        return new String[]{primNom, segNom, primApe, segApe};
    }

    //TABLAS
    //selecciona un país del catálogo que aun no este registrado BD
    public String[] paisAleatorio(String[] nombresExistentes) {
        int disponibles = 0;
        for (int i = 0; i < paises.length; i++) {
            if (!estaEn(nombresExistentes, paises[i][0])) {
                disponibles++;
            }
        }
        if (disponibles == 0) {
            return null;
        }
        int elegido = rdm.nextInt(disponibles);
        for (int i = 0; i < paises.length; i++) {
            if (!estaEn(nombresExistentes, paises[i][0])) {
                if (elegido == 0) {
                    return new String[]{paises[i][0], paises[i][1], paises[i][2]};
                }
                elegido--;
            }
        }
        return null;
    }

    //para cuando aun no hay paises registrados o no se requiere filtrar
    public String[] paisAleatorio() {
        return paisAleatorio(null);
    }

    //obtiene el gentilicio concordando el genero con el sexo de la persona
    public String nacionalidad(String nombrePais, String sexo) {
        for (int i = 0; i < paises.length; i++) {
            if (paises[i][0].equals(nombrePais)) {
                String g = paises[i][3];
                char ultima = g.charAt(g.length() - 1);
                if (sexo.equals("F") && ultima == 'o') {
                    String sinUltima = "";
                    for (int j = 0; j < g.length() - 1; j++) {
                        sinUltima = sinUltima + g.charAt(j);
                    }
                    g = sinUltima + "a";
                }
                return g;
            }
        }
        return nombrePais;
    }

    //selecciona un deporte no registrado aun en la base de datos
    public String[] deporteAleatorio(String[] nombresExistentes) {
        int disponibles = 0;
        for (int i = 0; i < deportes.length; i++) {
            if (!estaEn(nombresExistentes, deportes[i][0])) {
                disponibles++;
            }
        }
        if (disponibles == 0) {
            return null;
        }
        int elegido = rdm.nextInt(disponibles);
        for (int i = 0; i < deportes.length; i++) {
            if (!estaEn(nombresExistentes, deportes[i][0])) {
                if (elegido == 0) {
                    return new String[]{deportes[i][0], deportes[i][1], deportes[i][2]};
                }
                elegido--;
            }
        }
        return null;
    }

    //para cuando aun no hay deportes registrados o no se requiere filtrar
    public String[] deporteAleatorio() {
        return deporteAleatorio(null);
    }

    //genera los datos para la tabla 'sede'
    public String[] sedeAleatoria() {
        String nombSede = "Sede " + elegir(ciudades) + " " + entero(10, 999);
        String presupuesto = (entero(5, 800) * 1000000) + ".00";
        String[] resp = nombreCompleto(rdm.nextBoolean());
        return new String[]{nombSede, presupuesto, resp[0], resp[1], resp[2], resp[3]};
    }

    //genera los datos base de la tabla 'persona'
    public String[] personaAleatoria() {
        boolean mujer = rdm.nextBoolean();
        String[] n = nombreCompleto(mujer);
        String sexo = "M";
        if (mujer) {
            sexo = "F";
        }
        return new String[]{n[0], n[1], n[2], n[3], fechaNacimiento(18, 60), sexo};
    }

    //genera los atributos especificos de la tabla 'atleta'
    public String[] atletaAleatorio() {
        int estaturaCm = entero(150, 210);
        int pesoKg = entero(50, 110);
        return new String[]{conDecimales(estaturaCm), pesoKg + ".00"};
    }

    //devuelve un nivel de certificación valido para la tabla 'entrenador'
    public String nivelCertificacion() {
        return elegir(nivelesCert);
    }

    //genera años de experiencia y titulo para la tabla 'juez'
    public String[] juezAleatorio() {
        return new String[]{"" + entero(1, 35), elegir(certificacionesJuez)};
    }

    //genera los atributos propios de entrenador 
    public String[] entrenadorAleatorio() {
        return new String[]{nivelCertificacion()};
    }

    //selecciona el jefe en el combo de entrenadores
    //el indice 0 es la opcion "sin jefe" (NULL), por eso el jefe real empieza en el indice 1
    public void seleccionarJefeAleatorio(JComboBox<String> combo) {
        combo.setSelectedIndex(0);
        if (combo.getItemCount() > 1 && entero(1, 100) <= 60) {
            seleccionarAleatorio(combo, 1);
        }
    }

    //ACREDITACION relación 1:1 con PERSONA
    //genera nivel de acceso, fecha de emision y fecha de vencimiento
    public String[] acreditacionAleatoria() {
        int mes = entero(1, 10);
        int dia = entero(1, 28);
        String emision = añoJuegos + "-" + dosDigitos(mes) + "-" + dosDigitos(dia);
        String vencimiento = añoJuegos + "-" + dosDigitos(mes + entero(1, 2)) + "-" + dosDigitos(dia);
        return new String[]{elegir(nivelesAcceso), emision, vencimiento};
    }

    //PRUEBA entidad debil dependiente de DEPORTE
    //selecciona una prueba de la matriz PRUEBAS y le asigna una categoria valida
    public String[] pruebaAleatoria() {
        String[] p = pruebas[rdm.nextInt(pruebas.length)];
        return new String[]{p[0], elegir(categorias), p[1]};
    }

    //INSTALACION entidad debil dependiente de SEDE
    //genera los 8 atributos propios de 'instalacion'
    public String[] instalacionAleatoria() {
        String tipo = elegir(tiposInstalacion);
        String nombre = tipo + " " + elegir(apodosInstalacion);
        String capacidad = "" + (entero(2, 600) * 100);
        String cd = elegir(ciudades);
        String calle = elegir(prefijosCalle) + " " + elegir(nombresCalle);
        String cp = "" + entero(1000, 99999);
        while (cp.length() < 5) {
            cp = "0" + cp;
        }
        String col = elegir(colonias);
        String num = "" + entero(1, 9999);
        return new String[]{nombre, tipo, capacidad, cd, calle, cp, col, num};
    }

    //devuelve un servicio valido para la tabla multivaluada 'instalacion_servicio'
    public String servicio() {
        return elegir(servicios);
    }

    //COMPETENCIA
    //genera la fase y una fecha en el año de los juegos
    public String[] competenciaAleatoria() {
        return new String[]{elegir(fases), fechaEnAnio(añoJuegos)};
    }

    //ATLETA_COMPETENCIA tabla intermedia M:N con atributos propios
    //genera el resultado deportivo
    public String[] resultadoAleatorio() {
        int lugar = entero(1, 8);
        String medalla = "";
        if (lugar <= 3) {
            medalla = medallas[lugar - 1];
        }
        String marca = conDecimales(entero(500, 30000));
        return new String[]{marca, "" + lugar, medalla};
    }

    //multivaluados de PERSONA
    //enera un número telefónico de exactamente 10 dígitos
    public String telefono() {
        String tel = elegir(ladas);
        while (tel.length() < 10) {
            tel = tel + rdm.nextInt(10);
        }
        return tel;
    }

    //devuelve un idioma para la tabla multivaluada 'persona_idioma'
    public String idioma() {
        return elegir(idiomas);
    }

    //prueba rápida sin base de datos BORRARLA AL FINAL
    private void mostrar(String titulo, String[] datos) {
        String linea = titulo + ": ";
        for (int i = 0; i < datos.length; i++) {
            linea = linea + datos[i];
            if (i < datos.length - 1) {
                linea = linea + " | ";
            }
        }
        System.out.println(linea);
    }

    public void main(String[] args) {

        //PRUEBA QUE NO DEPENDE DEL MENU BORRRAR AL FINAL
        mostrar("Pais", paisAleatorio());
        mostrar("Deporte", deporteAleatorio());
        mostrar("Sede", sedeAleatoria());
        String[] per = personaAleatoria();
        mostrar("Persona", per);
        System.out.println("Nacionalidad: " + nacionalidad("México", per[5]));
        mostrar("Atleta", atletaAleatorio());
        System.out.println("Entrenador: " + nivelCertificacion());
        mostrar("Juez", juezAleatorio());
        mostrar("Acreditacion", acreditacionAleatoria());
        mostrar("Prueba", pruebaAleatoria());
        mostrar("Instalacion", instalacionAleatoria());
        System.out.println("Servicio: " + servicio());
        mostrar("Competencia", competenciaAleatoria());
        mostrar("Resultado", resultadoAleatorio());
        System.out.println("Telefono: " + telefono());
        System.out.println("Idioma: " + idioma());

        //Prueba de exclusión: con estos países ya registrados nunca debe salir ninguno de los dos
        String[] usados = {"México", "Canadá"};
        boolean repetido = false;
        for (int i = 0; i < 2000; i++) {
            String[] p = paisAleatorio(usados);
            if (p[0].equals("México") || p[0].equals("Canadá")) {
                repetido = true;
            }
        }
        System.out.println("Se repitió un país excluido: " + repetido);
    }
}
