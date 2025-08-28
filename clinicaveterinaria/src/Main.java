import java.time.LocalDateTime;

// ------------------------- PARTE A -------------------------
class Dueno {
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor completo
    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        this.id = id;
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setEmail(email);
        setDireccion(direccion);
    }

    // Constructor reducido (por defecto)
    public Dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "sin dirección");
    }

    // Getters y Setters con validaciones
    public long getId() { return id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isEmpty())
            throw new IllegalArgumentException("Nombre no puede ser nulo o vacío");
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("502-\\d{8}"))
            throw new IllegalArgumentException("Teléfono inválido");
        this.telefono = telefono;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email; // opcional, puede ser null
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        this.direccion = (direccion == null || direccion.isEmpty()) ? "sin dirección" : direccion;
    }

    public String resumen() {
        return "Dueño[" + id + "] " + nombreCompleto + " - Tel: " + telefono;
    }
}

class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor completo
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        setNombre(nombre);
        setEspecie(especie);
        setRaza(raza);
        setEdadMeses(edadMeses);
        setPesoKg(pesoKg);
    }

    // Constructor reducido
    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    // Getters y Setters con validaciones
    public long getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre;
    }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) {
        if (!(especie.equalsIgnoreCase("perro") || especie.equalsIgnoreCase("gato")))
            throw new IllegalArgumentException("Especie debe ser 'perro' o 'gato'");
        this.especie = especie;
    }

    public String getRaza() { return raza; }
    public void setRaza(String raza) {
        this.raza = (raza == null || raza.isEmpty()) ? "mestizo" : raza;
    }

    public int getEdadMeses() { return edadMeses; }
    public void setEdadMeses(int edadMeses) {
        if (edadMeses <= 0) throw new IllegalArgumentException("Edad inválida");
        this.edadMeses = edadMeses;
    }

    public double getPesoKg() { return pesoKg; }
    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) throw new IllegalArgumentException("Peso inválido");
        this.pesoKg = pesoKg;
    }

    public boolean esCachorro() {
        return especie.equalsIgnoreCase("perro") && edadMeses < 12;
    }

    public String resumen() {
        return "Paciente[" + id + "] " + nombre + " (" + especie + ", " + raza +
                ", " + edadMeses + " meses, " + pesoKg + "kg)";
    }
}

// ------------------------- PARTE D - Enum y Citas -------------------------
enum EstadoCita { PENDIENTE, REAGENDADA, CANCELADA, ATENDIDA }

class Cita {
    private long id;
    private Dueno dueno;
    private Paciente paciente;
    private LocalDateTime fecha;
    private EstadoCita estado;
    private String motivoCancelacion;

    public Cita(long id, Dueno dueno, Paciente paciente, LocalDateTime fecha) {
        this.id = id;
        this.dueno = dueno;
        this.paciente = paciente;
        setFecha(fecha);
        this.estado = EstadoCita.PENDIENTE;
    }

    public void setFecha(LocalDateTime fecha) {
        if (fecha.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("La fecha debe ser futura");
        this.fecha = fecha;
    }

    public void reagendar(LocalDateTime nuevaFecha) {
        if (estado == EstadoCita.PENDIENTE || estado == EstadoCita.REAGENDADA) {
            setFecha(nuevaFecha);
            estado = EstadoCita.REAGENDADA;
        }
    }

    public void cancelar(String motivo) {
        if (estado == EstadoCita.PENDIENTE || estado == EstadoCita.REAGENDADA) {
            estado = EstadoCita.CANCELADA;
            motivoCancelacion = motivo;
        }
    }

    public void marcarAtendida() {
        if (estado == EstadoCita.PENDIENTE || estado == EstadoCita.REAGENDADA) {
            estado = EstadoCita.ATENDIDA;
        }
    }

    public String resumen() {
        return "Cita[" + id + "] " + dueno.getNombreCompleto() +
                " con " + paciente.getNombre() + " el " + fecha +
                " – Estado: " + estado +
                (estado == EstadoCita.CANCELADA ? " (" + motivoCancelacion + ")" : "");
    }
}

// ------------------------- MAIN -------------------------
public class ClinicaVeterinaria {
    public static void main(String[] args) {
        // ---------------- Parte B: Datos ----------------
        Dueno[] duenos = new Dueno[500];
        Paciente[] pacientes = new Paciente[1000];

        for (int i = 0; i < duenos.length; i++) {
            long id = i + 1;
            String tel = "502-" + String.format("%08d", (int)(Math.random() * 100_000_000));
            duenos[i] = new Dueno(id, "Dueño " + id, tel);

            // Asignar 2 mascotas por dueño
            for (int j = 0; j < 2; j++) {
                int idx = i * 2 + j;
                String especie = (idx % 2 == 0) ? "perro" : "gato";
                int edad = (idx % 120) + 1;
                double peso = 1.0 + (idx % 30);
                pacientes[idx] = new Paciente(idx + 1, "Mascota " + (idx + 1), especie, "mestizo", edad, peso);
            }
        }

        // Verificación
        System.out.println("\nPrimeros 3 dueños:");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        System.out.println("\nPrimeras 6 mascotas:");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        // ---------------- Parte C: Reportes ----------------
        int cachorros = 0, perros = 0, gatos = 0;
        double sumaPesoPerros = 0, sumaPesoGatos = 0;

        for (Paciente p : pacientes) {
            if (p.esCachorro()) cachorros++;
            if (p.getEspecie().equalsIgnoreCase("perro")) {
                perros++;
                sumaPesoPerros += p.getPesoKg();
            } else {
                gatos++;
                sumaPesoGatos += p.getPesoKg();
            }
        }

        System.out.println("\nReporte:");
        System.out.println("Cachorros: " + cachorros);
        System.out.println("Perros: " + perros + ", Gatos: " + gatos);
        System.out.println("Peso promedio Perros: " + (sumaPesoPerros / perros));
        System.out.println("Peso promedio Gatos: " + (sumaPesoGatos / gatos));

        // Top 5 longevos
        Paciente[] top5 = new Paciente[5];
        for (Paciente p : pacientes) {
            for (int k = 0; k < 5; k++) {
                if (top5[k] == null || p.getEdadMeses() > top5[k].getEdadMeses()) {
                    for (int m = 4; m > k; m--) {
                        top5[m] = top5[m-1];
                    }
                    top5[k] = p;
                    break;
                }
            }
        }
        System.out.println("\nTop 5 Mascotas más longevas:");
        for (Paciente p : top5) {
            System.out.println(p.resumen());
        }

        // ---------------- Parte D: Citas ----------------
        Cita[] citas = new Cita[40];
        LocalDateTime base = LocalDateTime.now().plusDays(1);

        for (int i = 0; i < 40; i++) {
            long id = i + 1;
            Dueno d = duenos[i / 2];
            Paciente masc = pacientes[i];
            LocalDateTime fecha = base.withHour((i % 2 == 0) ? 10 : 11);

            citas[i] = new Cita(id, d, masc, fecha);

            if (id % 2 == 0) {
                citas[i].reagendar(fecha.plusDays(1));
            } else if (id % 3 == 0) {
                citas[i].cancelar("no puede asistir");
            } else {
                citas[i].marcarAtendida();
            }
        }

        System.out.println("\nCitas:");
        for (Cita c : citas) {
            System.out.println(c.resumen());
        }
    }
}
