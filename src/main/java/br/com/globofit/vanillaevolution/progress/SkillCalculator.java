package br.com.globofit.vanillaevolution.progress;

public final class SkillCalculator {

    private SkillCalculator() {
    }

    public static int calcularNivelMadeireiro(PlayerProgress progresso) {

        int arvores = progresso.getArvoresCortadas();

        if (arvores >= 300) return 4;
        if (arvores >= 150) return 3;
        if (arvores >= 50) return 2;
        if (arvores >= 10) return 1;

        return 0;
    }

}