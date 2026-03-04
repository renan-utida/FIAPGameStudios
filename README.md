# 🎮 Engenharia Game

Projeto acadêmico desenvolvido para a disciplina de **Arquitetura Orientada a Serviços (SOA) e Web Services**, sob orientação do professor **Salatiel Marinho**.

---

## 📋 Sobre o Projeto

A **FIAP Game Studios** está desenvolvendo o game **Engenharia Game**, onde o jogador assume o papel de um(a) engenheiro(a) que precisa completar missões técnicas.

Cada missão possui:
- Nível de dificuldade
- Pontuação gerada ao ser completada
- Regras de validação variáveis
- Estratégias de cálculo diferentes
- Preparação para futura validação via **WebService SOAP externo**

---

## 🏗️ Arquitetura

O projeto adota uma **arquitetura em camadas**, com base nos princípios de **Orientação a Objetos** e preparação para **SOA (Service-Oriented Architecture)**.

```
br.com.fiap.engenhariagame
├── ui/              → Camada de interface (Main.java)
├── application/     → Camada de aplicação (GameEngine.java)
├── service/         → Camada de serviços e regras de negócio
└── domain/          → Camada de domínio (entidades puras)
```

### Padrões e Princípios Aplicados

| Padrão / Princípio | Onde foi aplicado |
|---|---|
| **Strategy Pattern** | `BasicMissionValidatorService` e `AdvancedMissionValidatorService` como estratégias intercambiáveis de validação |
| **Dependency Inversion (DIP)** | `GameEngine` depende da interface `MissionValidatorService`, não de implementações concretas |
| **Injeção de Dependência** | Validador injetado no construtor do `GameEngine` |
| **Single Responsibility (SRP)** | `ScoreService` separado do `Player` para isolar a lógica de pontuação |
| **Open/Closed (OCP)** | Novas estratégias de validação podem ser adicionadas sem alterar o `GameEngine` |

---

## 📁 Estrutura de Classes

```
ui/
└── Main.java                            → Ponto de entrada da aplicação

application/
└── GameEngine.java                      → Orquestra execução das missões

service/
├── MissionValidatorService.java         → Interface de validação (contrato)
├── BasicMissionValidatorService.java    → Valida se dificuldade <= 5
├── AdvancedMissionValidatorService.java → Valida se dificuldade é par
└── ScoreService.java                    → Gerencia pontuação dos jogadores

domain/
├── Mission.java                         → Entidade de missão
└── Player.java                          → Entidade de jogador
```

---

## ▶️ Como Executar

**Pré-requisitos:** Java 17+ e IntelliJ IDEA

1. Clone ou abra o projeto no IntelliJ IDEA
2. Certifique-se de que o JDK está configurado
3. Execute a classe `Main.java` localizada em `br.com.fiap.engenhariagame.ui`

**Saída esperada:**

```
=== ENGENHARIA GAME 🎮 ===

Validador Básico (dificuldade <= 5)
Sucesso! | Missão: Configurar Rede     | Dificuldade: 4 | Pontos: +40 pts | Score atual: 40
Falhou!  | Missão: Implementar API     | Dificuldade: 7 | Pontos: -5 pts  | Score atual: 35

Validador Avançado (dificuldade par)
Sucesso! | Missão: Deploy em Produção  | Dificuldade: 6 | Pontos: +60 pts | Score atual: 95

Jogador : Renan
Pontuação Final: 95 pts
```

---

## 🌐 Preparação para SOA

O sistema foi projetado para suportar a futura integração com um **WebService SOAP externo** sem necessidade de alterar o núcleo da aplicação.

Como o `GameEngine` depende apenas da interface `MissionValidatorService`, basta criar uma nova implementação:

```java
public class SoapMissionValidatorService implements MissionValidatorService {

    @Override
    public boolean validate(Mission mission) {
        // Chamada ao WebService SOAP externo
        return soapClient.validate(mission);
    }
}
```

E injetá-la no `GameEngine` via `Main.java` — **sem alterar nenhuma outra classe**.

| Classe | Status na evolução SOA |
|---|---|
| `MissionValidatorService` | ✅ Não muda |
| `GameEngine` | ✅ Não muda |
| `BasicMissionValidatorService` | ✅ Não muda |
| `AdvancedMissionValidatorService` | ✅ Não muda |
| `SoapMissionValidatorService` | 🆕 Nova classe a ser criada |
| `Main` | ✏️ Apenas troca o validador injetado |

---

## 👨‍💻 Autor

[<img loading="lazy" src="https://github.com/user-attachments/assets/b4f96f4b-542e-4988-9bc1-b1acf22a41a1" width=115><br><sub>Renan Dias Utida</sub>](https://github.com/renan-utida)

**Renan Dias Utida**  - RM 558540
Estudante de Engenharia de Software - FIAP

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/renan-dias-utida-1b1228225/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/renan-utida)

---

## 📚 Disciplina

**Arquitetura Orientada a Serviços (SOA) e Web Services**  
Professor: Salatiel Marinho  
Instituição: FIAP — Faculdade de Informática e Administração Paulista
