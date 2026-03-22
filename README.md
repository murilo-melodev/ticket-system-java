# Ticket System — Java OOP

## Sobre o projeto

Sistema de abertura de tickets para reporte de problemas.
Cada ticket tem um ID único gerado automaticamente e pode ser
de três tipos: Bug Report, Feature Request ou Infrastructure Ticket.

Não foi ideia minha — pesquisei temas ricos para estudo que
pudessem evoluir com o tempo. Esse se encaixou bem.

---

## Por que construí esse projeto

Esse é meu segundo projeto em Java. O objetivo foi estudar
herança, polimorfismo e abstração na prática — e continuar
consolidando MVC e SRP, que são meu foco principal.

---

## O que aprendi

**Abstração**
Usei classe abstrata porque faz sentido aqui — um ticket genérico
não existe no sistema. Ele sempre será um tipo específico.
Se fosse classe normal, teria que repetir os mesmos atributos
em cada filho. A classe abstrata resolve isso.

**Herança e Polimorfismo**
Foram minha maior dificuldade. Polimorfismo não entendi de primeira.
Mas consigo explicar na prática — a lista é `List<Ticket>` porque
os três tipos herdam de `Ticket`. A lista pega todos porque
todos passam pelo pai.

**UUID**
Pesquisei sobre quando surgiu a necessidade de um ID único.
UUID se encaixou — gerado automaticamente, único e imutável,
sem precisar controlar manualmente.

**MVC e SRP**
É o que mais estudo e pratico. Cada classe tem sua própria
função — nada a mais, nada a menos.

---

## Dificuldades

- Métodos são minha principal fraqueza ainda
- Polimorfismo e herança — entendo, mas tenho dúvidas
- O `TicketService` errei várias vezes até acertar
- Buffer do Scanner — não tratei bem, sei que precisa melhorar
- O `case 3` tem algo a resolver — deixei propositalmente para corrigir depois

---

## O que faria diferente

Deixaria o código mais limpo. Sei que tem pontos fortes
e raros para um iniciante, mas também tem coisas que
precisam melhorar — principalmente o controle de entrada
de dados com o Scanner.

---

## Tecnologias

- Java
- IntelliJ IDEA
- Orientação a Objetos
- Arquitetura MVC

---

## Estrutura
```
src/
└── br/com/ticketsystem/
    ├── model/     → entidades e enums
    ├── service/   → lógica e manipulação de dados
    ├── view/      → menus e interação com o usuário
    └── main/      → inicialização do sistema
```

---

## Como rodar

1. Clone o repositório
2. Abra no IntelliJ
3. Execute `Main.java` em `br.com.ticketsystem.main`
4. Utilize o menu no console

---

## Próximos passos

- Validação de entradas com try/catch
- Data de criação com LocalDate
- Persistência com banco de dados
- API REST com Spring Boot — para rodar em qualquer
  máquina via HTTP, não só no meu terminal

---

## Autor

Murilo Vinicius Alves Melo
GitHub: github.com/murilo-melodev
LinkedIn: www.linkedin.com/in/murilovinicius-devmelo