public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe Seu peso para calcular seu IMC: ");
        float peso = scanner.nextFloat();

        System.out.println("Informe sua altura para poder calcular seu IMC: ");
        float altura = scanner.nextFloat();

        float IMC = peso / (altura * altura);

        if(IMC >= 18.5 && IMC <=24.9){
            System.out.printf("Você está com o peso ideal, com IMC de %.2f\n: ", IMC);
        }
        else if(IMC >= 25.0 && IMC <=29.9){
            System.out.printf("Você está com sobrepeso, com o IMC de %.2f\n: ", IMC);
        }
        else if(IMC >=30.0 && IMC <= 39.9){
            System.out.printf("Você está com obesidade, com o IMC de %.2f\n: ", IMC);
        }
        else if(IMC >= 40){
            System.out.printf("Você está com obesidade grave, com o IMC de %.2f\n: ", IMC);
        }
}