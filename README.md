# Bibliotech

Sistema de biblioteca em Java (console) desenvolvido para praticar Programação Orientada a Objetos (POO), separação em camadas, validação de dados e fluxo com Git/GitHub.

## Funcionalidades atuais
- Menu interativo no console com saída limpa (`0 - Sair`) e tratamento de opções inválidas.
- Cadastro de livros com validação para impedir códigos duplicados ou nulos.
- Listagem completa do acervo com formatação via `toString()` e tradução do status (`Disponível` / `Emprestado`).
- Busca de livro por código com tratamento para entradas não numéricas.

## Arquitetura e pacotes
- `model` (`Livro`): entidade do domínio e formatação de exibição.
- `service` (`LivroService`): regras de negócio, validações e delegação.
- `repository` (`LivroRepository`): armazenamento e consulta do acervo.
- `ui` (`Menu`): interação com o usuário e controle do fluxo do menu.
- `Main`: ponto de entrada da aplicação.

## Como executar
1. Abra o projeto no seu IDE Java (com JDK configurado).
2. Execute a classe `Main`.

## Próximos passos
- Empréstimo e devolução de livros (atualizando o status de disponibilidade).
- Persistência em arquivo ou banco de dados.
- Testes automatizados para `LivroService`.