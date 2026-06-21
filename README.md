# Banco de Dados: BDOO vs BDOR

Este repositório contém um estudo prático e comparativo entre dois paradigmas de Banco de Dados: **Orientado a Objetos (BDOO)** e **Objeto-Relacional (BDOR)**.

O objetivo principal é demonstrar, em código, como cada arquitetura lida com o armazenamento de objetos complexos e como (ou se) eles resolvem o **Descompasso de Impedância** (Impedance Mismatch).

## O Problema Central: Descompasso de Impedância
Na programação Orientada a Objetos, é comum termos estruturas aninhadas, como uma classe `Pessoa` que contém uma lista de `telefones`.
Bancos de dados relacionais clássicos (baseados em tabelas) não suportam o armazenamento de uma lista inteira dentro de uma única célula de coluna. A dificuldade de traduzir a memória (objetos) para o disco (tabelas) é chamada de Descompasso de Impedância.

Para provar isso na prática, este repositório é dividido em dois projetos independentes que salvam a mesma entidade de formas completamente diferentes.

---

## Projeto 1: Orientado a Objetos Puro (ObjectDB)
O primeiro projeto utiliza o **ObjectDB**, um BDOO nativo para Java.

* **Como funciona:** O banco fala a mesma linguagem da aplicação (Objetos). Não há conversão para tabelas nem uso de SQL.
* **O Resultado:** O objeto `Pessoa` e sua lista de `telefones` são persistidos diretamente da memória para o disco em um arquivo `.odb`, exatamente como foram criados.
* **Conclusão:** O Descompasso de Impedância é **eliminado** na raiz.

### Como rodar:
1. Navegue até a pasta do Projeto 1.
2. Execute a classe `Main.java`.
3. O banco de dados embutido (`banco_atividade.odb`) será gerado automaticamente na raiz do projeto.
4. *(Opcional)* Utilize a ferramenta ObjectDB Explorer para visualizar o objeto encapsulado salvo no arquivo.

---

## Projeto 2: Objeto-Relacional (PostgreSQL + Spring Boot)
O segundo projeto utiliza o ecossistema corporativo padrão: **Java Spring Boot**, **JPA/Hibernate (ORM)** e **PostgreSQL (BDOR)**.

* **Como funciona:** O PostgreSQL é relacional e exige tabelas estruturadas. Para salvar o mesmo objeto complexo, utilizamos o framework Hibernate atuando como um tradutor ORM (Object-Relational Mapping).
* **O Resultado:** O framework detecta que a lista não cabe em uma coluna e "quebra" o objeto, gerando scripts SQL pesados nos bastidores para criar **duas tabelas** (`pessoa` e `pessoa_telefones`) ligadas por uma `FOREIGN KEY`.
* **Conclusão:** O Descompasso de Impedância é **contornado** através de mapeamento, garantindo a integridade relacional, mas exigindo um processamento extra de tradução.

### Como rodar:
1. Certifique-se de ter o PostgreSQL instalado e rodando na porta padrão (`5432`).
2. Crie um banco de dados vazio chamado `apresentacao_bd` (via pgAdmin ou terminal).
3. Navegue até o arquivo `src/main/resources/application.properties` e insira as credenciais do seu banco local:
   ```properties
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha