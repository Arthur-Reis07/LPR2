# Trabalho Prático – Cadastro de Aluno de Academia

Projeto Java Swing com cadastro de aluno, gravação em SQL Server, limpeza de campos, apresentação dos dados em JSON e saída da aplicação.

## Requisitos

- JDK instalado (Java 11 ou superior recomendado).
- SQL Server/SQL Server Express instalado e iniciado. A configuração atual usa a instância local na porta TCP 1433 e autenticação integrada do Windows.
- Driver Microsoft JDBC para SQL Server (`mssql-jdbc-*.jre11.jar`) e a DLL nativa de autenticação integrada, ambos fora deste ZIP.

## Banco de dados

Execute `sql/script_banco.sql` no SQL Server. O script cria o banco `academia` e a tabela `dbo.tbalunos` se ainda não existirem; ele não apaga registros existentes.

A conexão fica em `src/br/edu/ifsp/cubatao/lpii/academia/dao/ConexaoDB.java`. Se o computador de destino usar outra instância, porta ou forma de autenticação, ajuste a URL e a configuração JDBC.

## Compilar e executar no Windows (CMD)

A partir da pasta do projeto, substitua os caminhos abaixo pelos caminhos reais do driver JDBC e da DLL `mssql-jdbc_auth-*.x64.dll` compatível com o Java instalado.

```bat
if not exist build\classes mkdir build\classes
javac -encoding UTF-8 -cp "C:\caminho\mssql-jdbc-13.6.0.jre11.jar" -d build\classes src\br\edu\ifsp\cubatao\lpii\academia\Main.java src\br\edu\ifsp\cubatao\lpii\academia\model\AlunoAcademia.java src\br\edu\ifsp\cubatao\lpii\academia\dao\AlunoAcademiaDAO.java src\br\edu\ifsp\cubatao\lpii\academia\dao\ConexaoDB.java src\br\edu\ifsp\cubatao\lpii\academia\util\JsonConverter.java src\br\edu\ifsp\cubatao\lpii\academia\view\CadastroAlunoAcademiaFrame.java
java -Djava.library.path="C:\caminho\auth\x64" -cp "build\classes;C:\caminho\mssql-jdbc-13.6.0.jre11.jar" br.edu.ifsp.cubatao.lpii.academia.Main
```

## Estrutura principal

- `Main.java`: inicializa a aplicação.
- `view/CadastroAlunoAcademiaFrame.java`: tela e eventos dos botões.
- `model/AlunoAcademia.java`: modelo do aluno.
- `dao/AlunoAcademiaDAO.java`: inclusão via JDBC/PreparedStatement.
- `dao/ConexaoDB.java`: conexão com o banco.
- `util/JsonConverter.java`: conversão para JSON.
- `sql/script_banco.sql`: criação do banco e da tabela.
