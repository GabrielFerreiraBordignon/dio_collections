import java.util.*;

abstract class Consultor implements Comparable<Consultor> {
    public String nome;
    public String nivel;
    public String especialidade;

    public Consultor(String nome, String nivel, String especialidade) {
        this.nome = nome;
        this.nivel = nivel;
        this.especialidade = especialidade;
    }

    @Override
    public int compareTo(Consultor outro) {
        return this.nome.compareTo(outro.nome);
    }
}

class ConsultorBackend extends Consultor {
    public ConsultorBackend(String nome, String nivel) {
        super(nome, nivel, "Backend");
    }
}

class ConsultorFrontend extends Consultor {
    public ConsultorFrontend(String nome, String nivel) {
        super(nome, nivel, "Frontend");
    }
}

class ConsultorDados extends Consultor {
    public ConsultorDados(String nome, String nivel) {
        super(nome, nivel, "Dados");
    }
}

class Equipe {
    public String nome;
    public List<Consultor> consultores = new ArrayList<>();

    public Equipe(String nome) {
        this.nome = nome;
    }

    public void adicionar(Consultor c) {
        consultores.add(c);
    }

    public List<Consultor> ordenados() {
        List<Consultor> lista = new ArrayList<>(consultores);
        Collections.sort(lista);
        return lista;
    }

}


public class DesafioDio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Equipe> equipes = new HashMap<>();

        Equipe alpha = new Equipe("Alpha");
        alpha.adicionar(new ConsultorBackend("Bruno", "Senior"));
        alpha.adicionar(new ConsultorDados("Lucas", "Pleno"));
        alpha.adicionar(new ConsultorFrontend("Maria", "Junior"));
        equipes.put("Alpha", alpha);

        Equipe beta = new Equipe("Beta");
        beta.adicionar(new ConsultorDados("Ana", "Senior"));
        beta.adicionar(new ConsultorBackend("Joao", "Junior"));
        equipes.put("Beta", beta);

        String nomeEquipe = sc.nextLine();
        Equipe equipe = equipes.get(nomeEquipe);

        if (equipe == null) {
            System.out.println("Equipe nao encontrada");
        }else if (Objects.equals(equipe.nome, "Alpha") || Objects.equals(equipe.nome, "Beta")) {
            Equipe tela = equipes.get(equipe.nome);
            for (int i = 0; tela.consultores.size() != i; i++) {
                System.out.println(tela.consultores.get(i).nome + " " + tela.consultores.get(i).especialidade + " " + tela.consultores.get(i).nivel);
            }
        } else {
            System.out.println("Equipe nao encontrada");
        }
    }
}