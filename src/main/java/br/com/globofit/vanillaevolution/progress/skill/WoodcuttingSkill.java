package br.com.globofit.vanillaevolution.progress.skill;

import br.com.globofit.vanillaevolution.progress.PlayerProgress;

public class WoodcuttingSkill implements Skill {

    @Override
    public int calcularNivel(PlayerProgress progresso) {

        int arvores = progresso.getArvoresCortadas();

        if (arvores >= 300) return 4;
        if (arvores >= 150) return 3;
        if (arvores >= 50) return 2;
        if (arvores >= 10) return 1;

        return 0;
    }
}