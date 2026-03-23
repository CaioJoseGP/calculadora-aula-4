package edu.caio.Calculadora;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
public class MathController {
    @RequestMapping(value = "/soma/{n1}/{n2}", method = RequestMethod.GET)
    public double soma(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if ((!isNumeric(n1)) || (!isNumeric(n2))) {
            throw new Exception();
        }

        return (convertToDouble(n1) + convertToDouble(n2));
    }

    @RequestMapping(value = "/subtracao/{n1}/{n2}", method = RequestMethod.GET)
    public double subtracao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if ((!isNumeric(n1)) || (!isNumeric(n2))) {
            throw new Exception();
        }

        return (convertToDouble(n1) - convertToDouble(n2));
    }

    @RequestMapping(value = "/multiplicacao/{n1}/{n2}", method = RequestMethod.GET)
    public double multiplicacao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if ((!isNumeric(n1)) || (!isNumeric(n2))) {
            throw new Exception();
        }

        return (convertToDouble(n1) * convertToDouble(n2));
    }

    @RequestMapping(value = "/divisao/{n1}/{n2}", method = RequestMethod.GET)
    public double divisao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if ((!isNumeric(n1)) || (!isNumeric(n2))) {
            throw new Exception();
        }

        return (convertToDouble(n1) / convertToDouble(n2));
    }

    @RequestMapping(value = "/raizQuadrada/{n1}", method = RequestMethod.GET)
    public double raizQuadrada(
            @PathVariable(value = "n1") String n1) throws Exception {
        if ((!isNumeric(n1))) {
            throw new Exception();
        }

        return (Math.sqrt(convertToDouble(n1)));
    }

    @RequestMapping(value = "/raizCubica/{n1}", method = RequestMethod.GET)
    public double raizCubica(
            @PathVariable(value = "n1") String n1) throws Exception {
        if ((!isNumeric(n1))) {
            throw new Exception();
        }

        return (Math.cbrt(convertToDouble(n1)));
    }

    @RequestMapping(value = "/potencia/{n1}/{n2}", method = RequestMethod.GET)
    public double potencia(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if ((!isNumeric(n1)) || (!isNumeric(n2))) {
            throw new Exception();
        }

        return (Math.pow(convertToDouble(n1), convertToDouble(n2)));
    }

    @RequestMapping(value = "/converterBinario/{n1}", method = RequestMethod.GET)
    public String converterBinario(
            @PathVariable(value = "n1") String n1) throws Exception {
        if ((!isNumeric(n1))) {
            throw new Exception();
        }

        return (Integer.toBinaryString(Integer.parseInt(n1)));
    }

    @RequestMapping(value = "/dezElevadoPotencia/{n1}", method = RequestMethod.GET)
    public double dezElevadoPotencia(
            @PathVariable(value = "n1") String n1) throws Exception {
        if ((!isNumeric(n1))) {
            throw new Exception();
        }

        return (Math.pow(10, convertToDouble(n1)));
    }

    @RequestMapping(value = "/fatorial/{n1}", method = RequestMethod.GET)
    public double fatorial(
            @PathVariable(value = "n1") String n1) throws Exception {
        if ((!isNumeric(n1))) {
            throw new Exception();
        }

        double numero = convertToDouble(n1);

        if (numero < 0) {
            throw new Exception("O número deve ser positivo.");
        }

        return (calculoFatorial(numero));
    }

    private double calculoFatorial(double n) {
        double resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    @RequestMapping(value = "/pi", method = RequestMethod.GET)
    public double pi() {
        return getValorPi();
    }

    private double getValorPi() {
        return Math.PI;
    }

    private double convertToDouble(String strNumber) throws Exception {
        if (strNumber == null)
            throw new Exception();

        String number = strNumber.replaceAll(",", ".");

        if (isNumeric(number))
            return (Double.parseDouble(number));
        else
            throw new Exception();
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null)
            return false;

        String number = strNumber.replaceAll(",", ".");

        return (number.matches("[-+]?[0-9]*\\.?[0-9]+")); // verifica se uma string corresponde ao padrão de um número
                                                          // decimal
    }
}