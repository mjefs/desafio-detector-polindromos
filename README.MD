Verificador de Palíndromos em Java
===================================

Este é um projeto simples em Java que verifica se uma palavra ou frase digitada pelo usuário é um palíndromo.
Um palíndromo é uma palavra ou frase que pode ser lida da mesma forma de trás para frente, desconsiderando espaços e diferenças entre maiúsculas e minúsculas.

Como funciona
-------------
1. O programa solicita ao usuário que digite uma palavra ou frase.
2. Remove os espaços e transforma todos os caracteres em minúsculos.
3. Inverte o texto digitado.
4. Compara o texto original com o texto invertido.
5. Exibe o resultado informando se é ou não um palíndromo.

Estrutura do Projeto
-------------------
src/
└── com/
    └── jefersonnascimento/
        └── program/
            └── Application.java

Exemplo de Uso
--------------
Digite uma palavra ou frase:
Socorram me subi no onibus em Marrocos
Resultado: É um palíndromo!

Digite uma palavra ou frase:
Comprei um carro
Resultado: Não é um palíndromo!

Tecnologias Utilizadas
---------------------
- Java 17+ (compatível com versões anteriores)
- Scanner para entrada de dados
