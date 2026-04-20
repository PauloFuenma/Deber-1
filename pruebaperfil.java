package ejeperfil.PruebaPerfilMedico;

import ejeperfil.PerfilMedico.perfilmedico;

import javax.swing.*;


public class pruebaperfil {
    public static void main(String[] args) {
        String nombre, apellido, sexo;
        int dia, mes, ano;
        double altura, peso;

        nombre = JOptionPane.showInputDialog("Ingrese el nombre");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido");
        sexo = JOptionPane.showInputDialog("Ingrese el sexo");
        dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dia"));
        mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes"));
        ano = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ano"));
        peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso"));
        altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el altura"));

        perfilmedico p1 = new perfilmedico(nombre, apellido, sexo, dia, mes, ano, altura, peso);

        String mensaje = "";
        mensaje += "DATOS DEL PERFIL MEDICO\n";
        mensaje += "Nombre: " + p1.getNombre() + "\n";
        mensaje += "Apellido: " + p1.getApellido() + "\n";
        mensaje += "Sexo: " + p1.getSexo() + "\n";
        mensaje += "Fecha de nacimiento: " + p1.mostrarFechaNacimiento() + "\n";
        mensaje += "Altura: " + p1.getAltura() + " cm\n";
        mensaje += "Peso: " + p1.getPeso() + " kg\n\n";

        mensaje += "RESULTADOS\n";
        mensaje += "Edad: " + p1.calcularEdad() + " años\n";
        mensaje += "Frecuencia cardiaca máxima: " + p1.calcularFrecuenciaMaxima() + " pulsaciones por minuto\n";
        mensaje += "Rango de frecuencia cardiaca esperada: " +
                p1.calcularFrecuenciaMinimaEsperada() + " - " +
                p1.calcularFrecuenciaMaximaEsperada() + " pulsaciones por minuto\n";
        mensaje += "BMI: " + String.format("%.2f", p1.calcularBMI()) + "\n\n";

        mensaje += "TABLA DE VALORES DEL BMI\n";
        mensaje += "Bajo peso: menos de 18.5\n";
        mensaje += "Normal: entre 18.5 y 24.9\n";
        mensaje += "Sobrepeso: entre 25 y 29.9\n";
        mensaje += "Obeso: 30 o más";

        JOptionPane.showMessageDialog(null, mensaje);
    }
}
