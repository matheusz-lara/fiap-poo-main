🖱️ Modelo de Mouse Virtual
Este documento descreve o funcionamento da classe Mouse, que serve como uma representação virtual de um mouse de computador dentro do sistema. Ela define as características do equipamento e as ações que ele pode realizar.

🛠️ O que este arquivo faz?
O código define três comportamentos principais para o mouse:

Movimentar o Cursor: Calcula a nova posição do cursor na tela. Ele leva em consideração a posição inicial, o quanto o mouse foi mexido e a velocidade configurada (DPI). O cursor só se move se o mouse estiver conectado.

Clicar: Simula a ação de pressionar o botão do mouse. Assim como no movimento, o clique só é registrado se o equipamento tiver uma conexão ativa.

Alterar Velocidade (DPI): Permite reajustar a sensibilidade do mouse, garantindo que a nova velocidade seja um valor válido (maior que zero).

⚠️ Regra de Uso
Para que as ações de movimentar ou clicar funcionem corretamente, é obrigatório que o mouse tenha um modo de conexão definido (por exemplo, "USB" ou "Bluetooth").

Caso contrário, o sistema não executará a ação e exibirá a mensagem: "Seu mouse não está conectado! Conecte e tente novamente."
