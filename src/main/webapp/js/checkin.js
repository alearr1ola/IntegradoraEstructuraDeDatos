var diagrama = document.querySelector('.diagrama-editable');

function herramientaActual() {
    return document.querySelector('input[name="herramienta"]:checked').value;
}

function pintarZona(indice, codigo) {
    var zona = diagrama.querySelector('.zona[data-zona="' + indice + '"]');
    for (var i = 0; i <= 4; i++) {
        zona.classList.remove('dano-' + i);
    }
    zona.classList.add('dano-' + codigo);
}

function actualizarContador() {
    var total = 0;
    document.querySelectorAll('.select-dano').forEach(function (select) {
        if (select.value !== '0') {
            total++;
        }
    });
    document.getElementById('contadorDanos').textContent = total;
}

function marcarZona(zona) {
    var indice = zona.getAttribute('data-zona');
    var select = document.getElementById('dano_' + indice);
    var herramienta = herramientaActual();
    if (select.value === herramienta) {
        select.value = '0';
    } else {
        select.value = herramienta;
    }
    pintarZona(indice, select.value);
    actualizarContador();
}

diagrama.querySelectorAll('.zona').forEach(function (zona) {
    zona.setAttribute('tabindex', '0');
    zona.setAttribute('role', 'button');
    zona.addEventListener('click', function () {
        marcarZona(zona);
    });
    zona.addEventListener('keydown', function (evento) {
        if (evento.key === 'Enter' || evento.key === ' ') {
            evento.preventDefault();
            marcarZona(zona);
        }
    });
});

document.querySelectorAll('.select-dano').forEach(function (select) {
    select.addEventListener('change', function () {
        pintarZona(select.getAttribute('data-zona'), select.value);
        actualizarContador();
    });
});
