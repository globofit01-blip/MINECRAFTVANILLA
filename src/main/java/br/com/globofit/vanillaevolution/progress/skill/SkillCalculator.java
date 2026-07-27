package br.com.globofit.vanillaevolution.progress.skill;

import br.com.globofit.vanillaevolution.progress.PlayerProgress;

public final class SkillCalculator {

    private static final WoodcuttingSkill MADEIREIRO =
            new WoodcuttingSkill();

    private SkillCalculator() {
    }

    public static int calcularNivelMadeireiro(PlayerProgress progresso) {
        return MADEIREIRO.calcularNivel(progresso);
    }

}