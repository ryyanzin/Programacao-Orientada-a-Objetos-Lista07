package model;

public class Pessoa {

    private int idade;

    public Pessoa(int idade) throws Idade {
        if (idade < 0 || idade > 150) {
            throw new Idade(
                    "Idade inválida! Digite uma idade entre 0 e 150."
            );
        }
        this.idade = idade;
    }

    public int getIdade() { return idade; }

}
