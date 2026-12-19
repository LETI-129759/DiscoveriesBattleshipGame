<img width="1193" height="629" alt="image" src="https://github.com/user-attachments/assets/9635740f-8193-4ce1-a322-d50da5c42d8c" /># Grupo: Paloco Tricolor

## Membros do Grupo TP01-2

| Número | Nome Completo | Curso |
| :--- | :--- | :--- |
| 129759 | Rodrigo Alves | Engenharia Telecomunicações e Informática |
| 129811 | Tiago Teixeira | Engenharia Telecomunicações e Informática |
| 129812 | Tiago Moura | Engenharia Telecomunicações e Informática |

## Tipos de Navios (Discoveries Battleship Game)

Todos os navios utilizados no jogo correspondem às embarcações da época dos Descobrimentos:

| Nome na Batalha Naval | Nome nos Descobrimentos | Nome em inglês | Dimensão (Quadrados) | Quantidade |
| :--- | :--- | :--- | :---: | :---: |
| Porta-aviões | Galeão | Galleon | 5 | 1 |
| Navio de 4 canhões | Fragata | Frigate | 4 | 1 |
| Navio de 3 canhões | Nau | Carrack | 3 | 2 |
| Navio de 2 canhões | Caravela | Caravel | 2 | 3 |
| Submarino | Barca | Barge | 1 | 4 |
## Regras do jogo
O jogo é feito num tabuleiro de 10x10, sendo as linhas de 0 - 9 e as colunas de A - J.

As jogadas são alternadas, alternando ao efetuar três disparos.

A logica é baseada em vetores, armazenando os tiros efetuados e também os navios vivos, não deixando repetir multiplos disparos na mesma localização.

O Jogador recebe informação do tipo de navio ao acertar um tiro.

Os navios são colocados de forma aleatória.

## Navios da Época dos Descobrimentos

Durante a Era dos Descobrimentos, os navegadores portugueses utilizaram diversos tipos de embarcações adaptadas às necessidades de exploração, comércio e defesa.

### 1. Caravela
A **caravela** foi a embarcação fundamental nos primórdios da expansão marítima portuguesa. Dotada de velas latinas (triangulares), permitia bolinar (navegar contra o vento).

* **Artigo na Wikipédia:** [Caravela (Wikipédia)](https://pt.wikipedia.org/wiki/Caravela)

<img width="500" height="386" alt="image" src="https://github.com/user-attachments/assets/6b3f4206-4b4c-4b4a-8652-5df90905f909" />

---

### 2. Nau
A **nau** era uma embarcação de grande porte, com velas redondas e estrutura robusta, ideal para longas viagens de transporte de carga, mantimentos e passageiros (como as rotas para a Índia).

* **Artigo na Wikipédia:** [Nau (Wikipédia)](https://pt.wikipedia.org/wiki/Nau)

<img width="500" height="386" alt="image" src="https://github.com/user-attachments/assets/9d04f7f3-9fb6-4ad2-804a-fc188f604e96" />


---

### 3. Galeão
O **galeão** era uma nave armada de grande porte, desenvolvida a partir do século XVI, combinando grande capacidade de carga com um forte poder de fogo para proteção contra piratas e frotas inimigas.

* **Artigo na Wikipédia:** [Galeão (Wikipédia)](https://pt.wikipedia.org/wiki/Gale%C3%A3o)

<img width="500" height="386" alt="image" src="https://github.com/user-attachments/assets/faa1ec62-8ce0-47de-8aca-5b5eee271aa5" />


---

### 4. Galé
A **galé** era uma embarcação movida principalmente a remos, utilizada sobretudo em águas costeiras e no Mediterrâneo para ações rápidas de combate e patrulha.

* **Artigo na Wikipédia:** [Galé (Wikipédia)](https://pt.wikipedia.org/wiki/Gal%C3%A9)

<img width="500" height="386" alt="image" src="https://github.com/user-attachments/assets/09d5b4d7-eb74-442a-8902-786015b8a6f5" />


---

### 5. Barca

A **barca** foi um dos primeiros tipos de embarcação utilizados no início das navegações portuguesas no século XV. Tinha apenas um mástil com uma vela quadrangular e era adequada para a navegação costeira. Foi numa barca que Gil Eanes dobrou o Cabo Bojador em 1434.

* **Artigo na Wikipédia:** [Barca (Wikipédia)](https://pt.wikipedia.org/wiki/Barca)
<img width="500" height="386" alt="image" src="https://github.com/user-attachments/assets/9e1719f9-3206-495f-a16f-9de2e4115909" />

## Erros

<img width="1000" height="772" alt="image" src="https://github.com/user-attachments/assets/9ecebec7-6a78-4882-949b-3e7ccce1aa7d" />
<img width="1448" height="217" alt="image" src="https://github.com/user-attachments/assets/716699eb-c620-41fc-bc22-81de98e3cec7" />
<img width="1193" height="629" alt="image" src="https://github.com/user-attachments/assets/d3a78412-86b4-453b-b5ce-3695df0d5905" />



Pelo que deu para perceber, o GitHub não nos está a deixar usar actions devido a uma "billing issue", não conseguimos perceber como resolver o problema, mas dá para perceber pelos insights e pelos ficheiros do workflow que era suposto dar mas não dá


## Deploy na Cloud (SnapDeploy)

O serviço está ativo em:
- **URL público:** https://battleship-13aa5.containers.snapdeploy.app

Para jogar a versão interativa em consola via Docker:
```bash
docker run --rm -it leti129759/battleship:1.0 cli

