# Baozi Store — API REST

Projeto acadêmico de Desenvolvimento Web Back-End (UNINTER).

Aluno: Fabricio Lami. RU: 5192232.

Repositório: https://github.com/fabriciolami/baozi-store

## Executar no Windows

Instale JDK 17 ou 21, Maven 3.9+ e Postman. Abra a pasta no VS Code e execute no terminal:

Execute os comandos na pasta `baozi-store`, onde está o arquivo `pom.xml`.

```powershell
java -version
mvn -version
mvn spring-boot:run
```

O H2 cria o banco relacional persistente automaticamente em `data/`. O servidor usa a porta 8080. Alternativamente, com MySQL instalado e usuário com permissão para criar o banco:

```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="SUA_SENHA"
mvn spring-boot:run '-Dspring-boot.run.profiles=mysql'
```

## Postman

Importe `postman/Baozi Store.postman_collection.json`. A variável `RU` já está configurada como `5192232`, e o nome utilizado nas requisições é `Fabricio5192232`. Execute cada requisição na ordem da coleção, tirando um print de cada (15 ao todo, incluindo os PUT opcionais). Os POST guardam os IDs automaticamente. Não repita um POST sem necessidade. DELETE deve começar por Pedido, depois Produto e Cliente. O DELETE retorna 204 sem corpo. Salve os prints no relatório editável e exporte em PDF.

### Validação executada em 29 de novembro de 2026

O comando `mvn -B clean verify` compilou os 10 arquivos Java e gerou o JAR com sucesso, usando JDK 17.0.16 e Maven 3.10.2. O projeto ainda não contém testes unitários.

A coleção completa foi executada com Newman contra uma instância local isolada da API, na porta 8081, usando H2 em memória. As 15 requisições e as 15 verificações de status HTTP passaram: POST retornou 201, GET e PUT retornaram 200 e DELETE retornou 204.

Os resultados observados e os corpos das respostas estão em [`validacao/resultados.json`](validacao/resultados.json).

Essa validação não substitui as 15 capturas da interface do Postman exigidas para o relatório. A execução normal continua usando a porta 8080 e o banco persistente em `data/`.

## GitHub

O repositório do projeto é `https://github.com/fabriciolami/baozi-store`. Para uma primeira publicação a partir de uma cópia ainda sem Git, execute na pasta do projeto:

```powershell
git init
git add .
git commit -m "Implementa API REST Baozi Store"
git branch -M main
git remote add origin https://github.com/fabriciolami/baozi-store.git
git push -u origin main
```

Use a URL real acima no relatório. Nunca publique credenciais. Antes da entrega, inclua as capturas reais do Postman no relatório editável e exporte a versão concluída em PDF.
