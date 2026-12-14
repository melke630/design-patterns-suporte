# Sistema de Suporte - Chain of Responsibility

Projeto do desafio Design Patterns com Java - DIO.

## Como funciona
O cliente abre um chamado e ele passa pela cadeia:
Atendente -> Suporte N1 -> Suporte N2 -> Gerente

Cada handler só resolve o nível que sabe resolver e passa pra frente se não conseguir. O cliente não precisa saber quem vai resolver.

## Como rodar
javac Main.java
java Main
