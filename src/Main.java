import java.util.Scanner;

class Question {
    String enunciado;
    String[] alternativas;
    char respostaCorreta;

    public Question(String enunciado, String[] alternativas, char respostaCorreta) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
    }

    public boolean verificarResposta(char respostaUsuario) {
        return Character.toLowerCase(respostaUsuario) == Character.toLowerCase(respostaCorreta);
    }

    public void exibirPergunta() {
        System.out.println(enunciado);
        char letra = 'a';
        for (String alternativa : alternativas) {
            System.out.println(letra + ") " + alternativa);
            letra++;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Question[] perguntas = new Question[15];

        perguntas[0] = new Question(
                "Qual é a capital do Brasil?",
                new String[]{"São Paulo", "Brasília", "Rio de Janeiro", "Salvador", "Belo Horizonte"},
                'b'
        );

        perguntas[1] = new Question(
                "Quanto é 7 x 8?",
                new String[]{"54", "56", "58", "60", "64"},
                'b'
        );

        perguntas[2] = new Question(
                "Quem escreveu 'Dom Casmurro'?",
                new String[]{"Machado de Assis", "José de Alencar", "Manuel Bandeira", "Carlos Drummond", "Monteiro Lobato"},
                'a'
        );

        perguntas[3] = new Question(
                "Qual é o planeta mais próximo do Sol?",
                new String[]{"Terra", "Vênus", "Mercúrio", "Marte", "Saturno"},
                'c'
        );

        perguntas[4] = new Question(
                "Qual a montanha mais alta do mundo?",
                new String[]{"Mauna Kea", "Dhaulagiri", "Monte Chimborazo", "Monte Everest", "Pico da Neblina"},
                'd'
        );

        perguntas[5] = new Question(
                "Qual é a fórmula química da água?",
                new String[]{"CO2", "H2O", "O2", "NaCl", "CH4"},
                'b'
        );

        perguntas[6] = new Question(
                "Em que ano o homem pisou na Lua pela primeira vez?",
                new String[]{"1965", "1969", "1972", "1959", "1975"},
                'b'
        );

        perguntas[7] = new Question(
                "Qual é o maior país em extensão territorial?",
                new String[]{"China", "Brasil", "Estados Unidos", "Rússia", "Canadá"},
                'd'
        );

        perguntas[8] = new Question(
                "Quem pintou a Mona Lisa?",
                new String[]{"Michelangelo", "Leonardo da Vinci", "Rafael", "Donatello", "Van Gogh"},
                'b'
        );

        perguntas[9] = new Question(
                "Qual desses é um loop em Java?",
                new String[]{"repeat", "foreach", "loop", "for", "iterate"},
                'd'
        );

        perguntas[10] = new Question(
                "Quanto tempo a Terra demora para dar uma volta completa em torno dela mesma?",
                new String[]{"Aproximadamente 24 horas", "365 dias", "7 dias", "365 ou 366 dias", "30 a 31 dias"},
                'a'
        );

        perguntas[11] = new Question(
                "Quem descobriu o Brasil em 1500?",
                new String[]{"Cristóvão Colombo", "Pedro Álvares Cabral", "Vasco da Gama", "Fernão de Magalhães", "Amerigo Vespucci"},
                'b'
        );

        perguntas[12] = new Question(
                "Qual destes animais é um mamífero?",
                new String[]{"Tubarão", "Jacaré", "Golfinho", "Cobra", "Galinha"},
                'c'
        );

        perguntas[13] = new Question(
                "Qual linguagem é usada para desenvolver apps Android?",
                new String[]{"Swift", "Kotlin", "Ruby", "C#", "PHP"},
                'b'
        );

        perguntas[14] = new Question(
                "Qual desses números é primo?",
                new String[]{"9", "12", "15", "17", "21"},
                'd'
        );

        int pontuacao = 0;

        for (int i = 0; i < perguntas.length; i++) {
            System.out.println("\nPergunta " + (i + 1) + ":");
            perguntas[i].exibirPergunta();

            System.out.print("Sua resposta (a/b/c/d/e): ");
            char resposta = scanner.next().charAt(0);

            if (perguntas[i].verificarResposta(resposta)) {
                System.out.println("✅ Correto!");
                pontuacao++;
            } else {
                System.out.println("❌ Errado! A resposta correta era: " + perguntas[i].respostaCorreta);
            }
        }

        System.out.println("\n--- FIM DO QUIZ ---");
        System.out.println("Você acertou " + pontuacao + " de " + perguntas.length + " perguntas!");
    }
}
