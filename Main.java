
class Chamado {
    String descricao;
    int nivel; // 1 = simples, 2 = médio, 3 = grave, 4 = crítico

    public Chamado(String descricao, int nivel) {
        this.descricao = descricao;
        this.nivel = nivel;
    }
}

// Handler abstrato
abstract class SuporteHandler {
    protected SuporteHandler proximo;

    public void setProximo(SuporteHandler proximo) {
        this.proximo = proximo;
    }

    public abstract void atender(Chamado chamado);
}

class Atendente extends SuporteHandler {
    @Override
    public void atender(Chamado chamado) {
        if (chamado.nivel == 1) {
            System.out.println("Atendente resolveu: " + chamado.descricao);
        } else if (proximo != null) {
            System.out.println("Atendente passou pra frente...");
            proximo.atender(chamado);
        }
    }
}

class SuporteNivel1 extends SuporteHandler {
    @Override
    public void atender(Chamado chamado) {
        if (chamado.nivel == 2) {
            System.out.println("Suporte N1 resolveu: " + chamado.descricao);
        } else if (proximo != null) {
            System.out.println("Suporte N1 passou pra frente...");
            proximo.atender(chamado);
        }
    }
}

class SuporteNivel2 extends SuporteHandler {
    @Override
    public void atender(Chamado chamado) {
        if (chamado.nivel == 3) {
            System.out.println("Suporte N2 resolveu: " + chamado.descricao);
        } else if (proximo != null) {
            System.out.println("Suporte N2 passou pra frente...");
            proximo.atender(chamado);
        }
    }
}

class Gerente extends SuporteHandler {
    @Override
    public void atender(Chamado chamado) {
        if (chamado.nivel == 4) {
            System.out.println("Gerente resolveu (crítico): " + chamado.descricao);
        } else {
            System.out.println("Ninguém conseguiu resolver: " + chamado.descricao);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Monta a cadeia
        SuporteHandler atendente = new Atendente();
        SuporteHandler n1 = new SuporteNivel1();
        SuporteHandler n2 = new SuporteNivel2();
        SuporteHandler gerente = new Gerente();

        atendente.setProximo(n1);
        n1.setProximo(n2);
        n2.setProximo(gerente);

        // Testa
        atendente.atender(new Chamado("Esqueci a senha", 1));
        System.out.println("---");
        atendente.atender(new Chamado("Sistema lento", 2));
        System.out.println("---");
        atendente.atender(new Chamado("Banco de dados fora do ar", 3));
        System.out.println("---");
        atendente.atender(new Chamado("Servidor pegando fogo", 4));
    }
}
