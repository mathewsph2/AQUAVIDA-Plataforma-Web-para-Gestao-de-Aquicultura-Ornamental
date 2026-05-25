# AquaVida — Sistema de Gestão de Aquicultura

Sistema web para gestão de aquários e aquicultura, desenvolvido como projeto acadêmico. Permite o controle completo do ciclo de vida dos peixes: entrada via compra, monitoramento em tanques, reprodução e venda.

---

## Tecnologias utilizadas

### Linguagem e plataforma
- **Java 17** — versão LTS utilizada para aproveitar recursos modernos como streams, lambdas e a API `java.time`.
- **Jakarta EE 10** — especificação utilizada para Servlets, JSP e JPA (migração do namespace `javax.*` para `jakarta.*`).

### Build e dependências
- **Maven** — gerenciamento de dependências e ciclo de build. O `pom.xml` centraliza versões de todas as bibliotecas e configura o plugin do compilador para Java 17.

### Persistência
- **JPA (Jakarta Persistence API)** — abstração de persistência usada para mapear entidades Java para tabelas relacionais via anotações (`@Entity`, `@Table`, `@ManyToOne`, `@OneToMany`, etc.).
- **Hibernate 6** — implementação do JPA. Configurado via `persistence.xml` com `hbm2ddl.auto=update` para criação e atualização automática do schema durante o desenvolvimento.
- **MySQL** — banco de dados relacional. Driver `mysql-connector-j` configurado no `pom.xml`.

### Camada web
- **Jakarta Servlets** — controladores HTTP mapeados via `@WebServlet`. Cada módulo tem um servlet central (Controller) que delega para classes de ação.
- **JSP (Jakarta Server Pages)** — camada de visualização. Todas as views foram migradas de scriptlets Java para JSTL.
- **JSTL (Jakarta Standard Tag Library)** — taglib usada nas views para iteração (`c:forEach`), condicionais (`c:choose`, `c:if`), formatação de datas e moedas (`fmt:formatDate`, `fmt:formatNumber`) e eliminação de scriptlets Java nas páginas.

### Servidor
- **Jetty (embarcado)** — servidor utilizado em desenvolvimento via plugin Maven. Permite rodar o projeto sem instalar um servidor externo.





### SEGURANÇA

- **BCrypt** — algoritmo de hash utilizado para armazenar senhas de usuários e clientes. Implementado via utilitário `PasswordUtils`. A verificação usa `PasswordUtils.verifyPassword()` para comparar a senha informada com o hash armazenado sem precisar descriptografar.



# Regras aplicadas por perfil (Tabela 1)


| Perfil          | Ver lista | Editar | Excluir | Cadastrar   |
|-----------------|-----------|--------|---------|-------------|
| **ADMIN**       | ✅        | ✅     | ✅      | ✅        |
| **OPERADOR**    | ✅        | ✅     | ❌      | ❌        |
| **FUNCIONARIO** | ✅        | ❌     | ❌      | ❌        |



# Resumo das regras aplicadas na vizualização do menu do administrador (Tabela 2)

| Item                          | ADMIN | OPERADOR | FUNCIONARIO |
|-------------------------------|:-----:|:--------:|:-----------:|
| Inscritos Newsletter          | ✅    | ❌       | ❌          |
| Cadastrar (todos os módulos)  | ✅    | ❌       | ❌          |
| Listar (todos os módulos)     | ✅    | ✅       | ✅          |
| Nova Venda / Nova Compra      | ✅    | ❌       | ❌          |
| Histórico Vendas / Compras    | ✅    | ✅       | ✅          |



### Aplicação de Filtro de segurança na ACTION de peixe conforme as regras definidas na tebela 1.


### Bloqueio de acesso pela URL

- Migras as JSPs para /WEB-INF. Arquivos dentro de /WEB-INF não podem ser acessados diretamente pela URL — o servidor bloqueia automaticamente. Só podem ser acessados via forward do controller.

### Exemplo aplicado à PEIXES: 

```
WEB-INF/
└── views/
    ├── peixes/
    │   └── cadastrarPeixe.jsp
```


# Ajustes no Front-end 

- Ocultado botões conforme perfil de usuário. 


# Páginas de erro personalizadas

- Criado 404.jsp para mensagem amigável ao usuário caso ele tente acessar alguma página via URL:

Criado o arquivo *web.xml* : 
```
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="https://jakarta.ee/xml/ns/jakartaee
         https://jakarta.ee/xml/ns/jakartaee/web-app_6_0.xsd"
         version="6.0">

    <error-page>
        <error-code>404</error-code>
        <location>/404.jsp</location>
    </error-page>

    <error-page>
        <error-code>403</error-code>
        <location>/404.jsp</location>
    </error-page>

    <error-page>
        <error-code>500</error-code>
        <location>/erro.jsp</location>
    </error-page>

</web-app>
```


### Frontend
- **Bootstrap 5** — framework CSS para layout responsivo, componentes (cards, tables, badges, progress bars, alerts) e utilitários.
- **Bootstrap Icons** — ícones usados no menu e nas ações das tabelas.
- **AOS (Animate on Scroll)** — biblioteca de animações de entrada usada nas seções das páginas.

---

## Arquitetura

O projeto segue o padrão **Front Controller + Command**, inspirado no MVC clássico adaptado para Jakarta Servlets.

```
Browser
   │
   ▼
XxxController (@WebServlet)        ← Front Controller
   │  url = req.getRequestURI()
   │  comandos.get(url).execute()
   ▼
CallXxxAcao (implements ActionsCommander)   ← Command
   │  lógica da ação
   │  req.setAttribute(...)
   ▼
JSP (view)                         ← View
```

### Por que esse padrão?

O servlet original (`PeixeServlet`, `TanqueServlet`, etc.) concentrava toda a lógica em um único `doPost()`. À medida que o sistema crescia, isso criaria uma "God Class" impossível de manter. A refatoração para o padrão Command trouxe:

- **Responsabilidade única** — cada classe `Call*` tem uma única razão para existir.
- **Extensibilidade** — adicionar uma nova rota é criar uma classe e registrar no mapa. Nada existente é alterado.
- **Legibilidade** — o `HashMap` de comandos no Controller documenta todas as rotas do módulo em um só lugar.

---


## Estrutura de Diretórios - Projeto Java Web (MVC)

```
br
└── com
└── matheus
├── controller
│   └── (Servlets responsáveis pelo controle das requisições)
├── dao
│   └── (Classes DAO para acesso ao banco de dados)
├── model
│   └── (Classes Bean representando entidades como Peixe, Tanque, Venda, etc.)
├── service
│   └── (Regras de negócio e lógica de aplicação)
├── util
│   └── (Classes utilitárias, helpers, conexões, validações)
└── view
└── (Páginas JSP e templates da interface do usuário)
```



## Estrutura de pacotes

```
br.com.matheus
├── controller
│   ├── PeixeController.java
│   ├── TanqueController.java
│   ├── FornecedorController.java
│   ├── ClienteController.java
│   ├── UsuarioController.java
│   ├── CompraController.java
│   ├── VendaController.java
│   ├── ParametroAguaController.java
│   ├── ReproducaoController.java
│   ├── DashboardController.java
│   └── actions
│       ├── ActionsCommander.java       ← interface contrato
│       ├── peixe/
│       ├── tanque/
│       ├── fornecedor/
│       ├── cliente/
│       ├── usuario/
│       ├── compra/
│       ├── venda/
│       ├── parametroagua/
│       ├── reproducao/
│       └── dashboard/
├── dao
│   ├── IDAOGenerics.java               ← DAO base genérico
│   ├── PeixeDAO.java
│   ├── TanqueDAO.java
│   ├── FornecedorDAO.java
│   ├── ClienteDAO.java
│   ├── UsuarioDAO.java
│   ├── CompraDAO.java
│   ├── ItemCompraDAO.java
│   ├── VendaDAO.java
│   ├── ItemVendaDAO.java
│   ├── ParametroAguaDAO.java
│   ├── ReproducaoDAO.java
│   └── PeixesPorTanqueDAO.java
├── model
│   ├── Peixe.java
│   ├── Tanque.java
│   ├── Fornecedor.java
│   ├── Cliente.java
│   ├── Usuario.java
│   ├── Compra.java
│   ├── ItemCompra.java
│   ├── Venda.java
│   ├── ItemVenda.java
│   ├── ParametroAgua.java
│   ├── Reproducao.java
│   ├── Perfil.java                     ← enum: ADMIN, FUNCIONARIO, OPERADOR
│   ├── TipoCliente.java                ← enum: DOMESTICO, LOJISTA
│   └── DTO
│       └── UserLoginDTO.java
└── util
    └── PasswordUtils.java
```

---

## Módulos implementados

### Peixes
Cadastro, edição, exclusão e busca por nome. Cada peixe pode ter um fornecedor vinculado e aparece em itens de venda.

### Tanques
Cadastro completo com capacidade, ocupação, volume, tipo e localização. O campo `ocupacao` é atualizado automaticamente nas operações de compra, venda e reprodução. O método `estaLotado()` é usado para bloquear tanques cheios nos selects do formulário.

### Fornecedores
Cadastro com CNPJ/CPF. Vinculado às compras para rastreabilidade de origem dos peixes.

### Clientes
Cadastro com tipo (`DOMESTICO` ou `LOJISTA`). Senha armazenada com BCrypt. Login separado da área administrativa.

### Usuários
Perfis `ADMIN`, `FUNCIONARIO` e `OPERADOR`. Controle de acesso via sessão. Senhas hasheadas com BCrypt e guard de re-hash no `alterar()` para não hashear um hash já existente.

### Compras (entrada de peixes)
Fluxo em 2 etapas: cabeçalho (fornecedor, forma de pagamento) → itens (peixe, tanque, quantidade, valor). Ao salvar cada item a ocupação do tanque é incrementada e o valor total da compra é recalculado. Exclusão de compras não é permitida — `apagar()` lança `UnsupportedOperationException`.

### Vendas (saída de peixes)
Mesmo fluxo em 2 etapas da compra. O select de tanques é carregado dinamicamente via `fetch()` consultando `ItemCompra` para exibir apenas tanques que realmente receberam aquele peixe (Opção B de rastreabilidade). Ao salvar cada item a ocupação do tanque é decrementada. Exclusão de vendas também não é permitida.

### Parâmetros da água
Registro de temperatura, pH, amônia, nitrito e oxigênio por tanque. O método `estaForaDoIdeal()` no model verifica automaticamente se os valores estão dentro dos limites aceitáveis e é usado tanto na listagem quanto no dashboard para gerar alertas.

### Reprodução
Fluxo em 2 etapas: selecionar tanque → informar filhotes sobreviventes por espécie. Os peixes disponíveis no tanque são buscados via `PeixesPorTanqueDAO` que consulta `ItemCompra` agrupado por peixe. Ao confirmar, é salvo um registro de `Reproducao` por espécie com filhotes > 0 e a ocupação do tanque é incrementada com o total de sobreviventes.

### Dashboard
Consolida dados de todos os DAOs em uma única tela. Exibe KPIs gerais, alertas automáticos de lotação e parâmetros, progress bars de ocupação dos tanques, último parâmetro registrado com indicadores visuais, reproduções recentes e histórico de vendas e compras. Os percentuais de ocupação são calculados no Java e passados via `HashMap<Integer, Integer>` para evitar limitações do JSTL com `Math.round()`.

---

## Decisões técnicas relevantes

### EntityManager por método (DAO)
Cada método dos DAOs cria seu próprio `EntityManager`, opera dentro de `try/finally` e garante `em.close()` ao final. Isso evita dois problemas críticos que surgiram durante o desenvolvimento:

- **Detached instance no delete** — ao reusar o EM entre chamadas, o objeto buscado ficava detached e o `remove()` falhava.
- **Transaction not successfully started** — o `alterar()` tentava iniciar transação em um EM já encerrado pela chamada anterior.

### Guard de re-hash no alterar()
No `UsuarioDAO` e `ClienteDAO`, o `alterar()` verifica se a senha já é um hash BCrypt antes de re-hashear:

```java
if (!obj.getSenha().startsWith("$2")) {
    obj.setSenha(PasswordUtils.hashPassword(obj.getSenha()));
}
```

Isso permite editar outros campos sem redefinir a senha, e só re-hasheia quando uma nova senha é informada.

### Senha opcional na edição
Nos formulários de edição de usuário e cliente, o campo senha não é obrigatório. Se deixado em branco, o controller não chama `setSenha()` e o hash existente é preservado pelo `merge()` do JPA.

### Coleções JPA e o problema do alterar()
No `CallSavePeixe`, ao editar um peixe, o sistema busca o objeto do banco antes de alterar os campos. Isso preserva a coleção `itensVenda` (mapeada com `cascade=ALL_DELETE_ORPHAN`) no objeto gerenciado, evitando o `RollbackException` que ocorre quando o Hibernate detecta que uma coleção com `orphanRemoval` foi "abandonada".

### Rastreabilidade na venda
Ao selecionar um peixe para venda, o sistema carrega apenas os tanques onde aquele peixe foi alocado via `ItemCompra`, usando uma query com `SELECT DISTINCT ic.tanque FROM ItemCompra ic WHERE ic.peixe.id = :peixeId AND ic.tanque.ocupacao > 0`. Isso garante que o operador só vende de tanques que realmente contêm aquele peixe, evitando subtrair ocupação do lugar errado.

### Modo leitura vs. edição nas telas de itens
As telas `itensCompra.jsp`, `itensVenda.jsp` e similares servem tanto para edição (durante o cadastro) quanto para consulta (via histórico). A distinção é feita pelo parâmetro `ver=1` na URL, convertido para o atributo `somenteLeitura` no request, que controla a visibilidade do formulário e dos botões via `c:if` no JSP.

### Compras e vendas imutáveis
Por decisão de negócio, compras e vendas não podem ser excluídas após registradas, para preservar o histórico financeiro e de rastreabilidade. Os métodos `apagar()` nos DAOs correspondentes lançam `UnsupportedOperationException` para deixar explícita essa restrição a nível de código.

---

## Como executar

**Pré-requisitos:** Java 17, Maven 3.8+, MySQL 8+.

```bash
# 1. Criar o banco de dados
mysql -u root -p -e "CREATE DATABASE lembretesdb CHARACTER SET utf8mb4;"

# 2. Configurar conexão em src/main/resources/META-INF/persistence.xml
#    Ajustar url, user e password conforme seu ambiente

# 3. Compilar e rodar com Jetty
mvn jetty:run

# 4. Acessar no navegador
http://localhost:8080
```

---

## Melhorias futuras sugeridas

- Implementação adicional do diretório SERVICE para centralização das regras de negócio. 
- Implementação dos tratamentos de exceções adequados para cada funcionalidade. No projeto só há um tratamento genérico quando estoura erros 404 e 500. 

- Controle de acesso por perfil no `doRequest()` de cada controller usando `usuario.getPerfil()`.
- Validação de capacidade do tanque antes de salvar item de compra ou reprodução, evitando ultrapassar o limite.
- Remoção de item individual de compra/venda com rota `/compras/itens/delete` e ajuste de ocupação e valor total.
- Relatórios exportáveis (PDF/Excel) de vendas por período, estoque por tanque e histórico de parâmetros.
- Paginação nas listagens para tabelas com muitos registros.
- API REST para integração com aplicativo mobile ou dashboard externo.

