# Orquestrador de Atendimento - Segurança Eletrônica

Trabalho Prático para a Unidade Curricular de Modelos, Métodos e Técnicas de Engenharia de Software.
**Instituição:** UniBH  
**Professor:** Lucas Goulart Silva  
**Aluno:** Pedro Henrique Meira dos Santos.

---

## 1. Definição do Problema

### Contexto Real
Empresas de monitoramento e instalação de segurança eletrônica lidam diariamente com um alto volume de eventos gerados por hardwares em campo (disparos de alarme, falhas de comunicação em centrais IP, quedas de videoporteiros como o Allo WT7, entre outros).

### Dificuldades Atuais (Dores do Negócio)
* **Alocação Manual e Ineficiente:** A triagem dos eventos e a escala de qual técnico irá atender o chamado ocorrem de forma manual ou via chats de mensagem, gerando gargalos e erros de priorização.
* **Falta de Mapeamento de Especialidades:** Eventos críticos de invasão concorrem na mesma fila que manutenções preventivas de rotina, e técnicos sem o perfil adequado podem ser enviados para resolver falhas complexas de infraestrutura de rede e hardware por falta de automação.

### Solução Proposta
O sistema é um back-end desenvolvido em Java que atua como um **Orquestrador de Atendimento de Eventos de Segurança**. Ele recebe os eventos gerados pelos hardwares de campo, processa a gravidade e o tipo do problema automaticamente, e gera uma Ordem de Serviço (OS) vinculada ao perfil do técnico correto (Pronta Resposta ou Infraestrutura) utilizando padrões de projeto.

---

## 2. Levantamento e Análise de Requisitos (Abordagem Ágil)

### Atores Envolvidos
* **Hardware/Dispositivo de Campo:** Dispara os eventos de falha ou violação para o sistema.
* **Operador de Monitoramento:** Acompanha o painel de ordens de serviço geradas.
* **Técnico de Campo:** Recebe a Ordem de Serviço direcionada especificamente para sua especialidade.

### User Stories (Histórias de Usuário)

* **US01 - Registro de Evento de Campo**
    * *História:* Como um Sistema de Monitoramento (Hardware), eu quero enviar um evento de falha ou disparo para o back-end para que ele seja processado e registrado.
    * *Critérios de Aceitação:* O evento deve conter obrigatoriamente um ID único, tipo do dispositivo, descrição e nível de criticidade (ALTA, MEDIA ou BAIXA).

* **US02 - Triagem e Alocação Automática (Pattern Strategy)**
    * *História:* Como um Operador da Empresa de Segurança, eu quero que o sistema selecione automaticamente o técnico correto com base na especialidade exigida pelo evento.
    * *Critérios de Aceitação:* Eventos de criticidade ALTA devem acionar a estratégia de pronto atendimento. Eventos de falha técnica de hardware devem acionar técnicos especialistas em infraestrutura.

* **US03 - Geração da Ordem de Serviço**
    * *História:* Como um Técnico de Campo, eu quero receber os detalhes da Ordem de Serviço gerada para saber exatamente qual hardware apresenta falha antes de me deslocar até o cliente.

---

## 3. Engenharia de Software e Arquitetura

A solução foi implementada em Java seguindo rigorosamente as boas práticas arquiteturais:
* **SOLID:** Princípio da Responsabilidade Única (SRP) aplicado na separação das camadas, e o Princípio do Aberto/Fechado (OCP) garantido pelo uso de interfaces de estratégia.
* **Design Pattern Strategy:** Utilizado para encapsular os diferentes algoritmos de alocação de técnicos (`AlocacaoUrgente` e `AlocacaoHardware`), permitindo que novas regras de negócio sejam criadas no futuro sem alterar o código existente.

### Diagrama de Classes
*(Insira a imagem do seu diagrama do Draw.io aqui no repositório e vincule-a abaixo)*
![Diagrama de Classes](documentacao/diagrama_classes.png)

---

## 4. Como Executar a Aplicação

### Pré-requisitos
* Java JDK (versão 11 ou superior).
* IDE de sua preferência (Recomendado: IntelliJ IDEA).

### Passos para Execução
1. Clone o repositório para sua máquina local.
2. Abra o projeto na sua IDE.
3. Certifique-se de que a pasta `src` está marcada como Root de Códigos Fontes (`Sources Root`).
4. Navegue até o arquivo `src/MainTeste.java`.
5. Execute o arquivo (botão Run/Play da IDE) para rodar a suíte de testes unitários automatizados que valida os fluxos de alocação no console.