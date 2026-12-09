var LETRAS = 'A-Za-zÁÉÍÓÚÜÑáéíóúüñ';

var FILTROS = {
    nombre:    { prohibidos: new RegExp('[^' + LETRAS + ' ]', 'g'), mensaje: 'Solo letras y espacios.' },
    digitos:   { prohibidos: /[^0-9]/g, mensaje: 'Solo números.' },
    direccion: { prohibidos: new RegExp('[^' + LETRAS + '0-9 .,#/°-]', 'g'), mensaje: 'Solo letras, números, espacios y . , # - / °' },
    marca:     { prohibidos: new RegExp('[^' + LETRAS + ' -]', 'g'), mensaje: 'Solo letras, espacios y guiones.' },
    modelo:    { prohibidos: new RegExp('[^' + LETRAS + '0-9 -]', 'g'), mensaje: 'Solo letras, números, espacios y guiones.' },
    color:     { prohibidos: new RegExp('[^' + LETRAS + ' ]', 'g'), mensaje: 'Solo letras y espacios.' },
    motor:     { prohibidos: new RegExp('[^' + LETRAS + '0-9 .,/-]', 'g'), mensaje: 'Solo letras, números, espacios y . , - /' },
    vin:       { prohibidos: /[^A-HJ-NPR-Z0-9]/g, mayusculas: true, mensaje: 'Solo letras y números, sin I, O ni Q.' },
    placas:    { prohibidos: /[^A-Z0-9-]/g, mayusculas: true, mensaje: 'Solo letras, números y guiones.' },
    usuario:   { prohibidos: /[^A-Za-z0-9]/g, mensaje: 'Solo letras y números.' },
    busqueda:  { prohibidos: new RegExp('[^' + LETRAS + '0-9 -]', 'g'), mensaje: 'Solo letras, números, espacios y guiones.' },
    texto:     { prohibidos: new RegExp('[^' + LETRAS + '0-9 \\r\\n.,;:¿?¡!()%/-]', 'g'), mensaje: 'Solo letras, números, espacios y . , ; : ( ) - / ¿ ? ¡ ! %' }
};

function avisar(campo, mensaje) {
    var aviso = campo.parentNode.querySelector('.aviso-campo');
    if (!aviso) {
        aviso = document.createElement('span');
        aviso.className = 'aviso-campo';
        aviso.setAttribute('role', 'status');
        campo.insertAdjacentElement('afterend', aviso);
    }
    aviso.textContent = mensaje;
    clearTimeout(aviso.temporizador);
    aviso.temporizador = setTimeout(function () {
        aviso.textContent = '';
    }, 2500);
}

function filtrar(campo, mostrarAviso) {
    var filtro = FILTROS[campo.getAttribute('data-filtro')];
    var original = campo.value;
    var limpio = filtro.mayusculas ? original.toUpperCase() : original;
    limpio = limpio.replace(filtro.prohibidos, '');

    if (campo.tagName === 'TEXTAREA') {
        limpio = limpio.replace(/^\s+/, '').replace(/ {2,}/g, ' ');
    } else {
        limpio = limpio.replace(/^[\s-]+/, '').replace(/\s{2,}/g, ' ').replace(/-{2,}/g, '-');
    }

    if (limpio !== original) {
        var cursor = campo.selectionStart - (original.length - limpio.length);
        campo.value = limpio;
        if (cursor >= 0 && document.activeElement === campo) {
            campo.setSelectionRange(cursor, cursor);
        }
        if (mostrarAviso && limpio.length < original.length) {
            avisar(campo, filtro.mensaje);
        }
    }
}

document.querySelectorAll('[data-filtro]').forEach(function (campo) {
    filtrar(campo, false);
    campo.addEventListener('input', function () {
        filtrar(campo, true);
    });
    campo.addEventListener('change', function () {
        campo.value = campo.value.trim();
    });
});

document.querySelectorAll('input[type="number"]').forEach(function (campo) {
    campo.addEventListener('keydown', function (evento) {
        if (['e', 'E', '+', '-', '.', ','].indexOf(evento.key) !== -1) {
            evento.preventDefault();
            avisar(campo, 'Solo números enteros.');
        }
    });
    campo.addEventListener('paste', function (evento) {
        var pegado = (evento.clipboardData || window.clipboardData).getData('text');
        if (/[^0-9]/.test(pegado)) {
            evento.preventDefault();
            avisar(campo, 'Solo números enteros.');
        }
    });
});

document.querySelectorAll('[data-distinto-de]').forEach(function (campo) {
    var otro = campo.form.elements[campo.getAttribute('data-distinto-de')];
    function revisar() {
        if (campo.value !== '' && campo.value === otro.value) {
            campo.setCustomValidity('Debe ser distinto al teléfono celular.');
        } else {
            campo.setCustomValidity('');
        }
    }
    campo.addEventListener('input', revisar);
    otro.addEventListener('input', revisar);
});

document.querySelectorAll('[data-minimo]').forEach(function (campo) {
    var minimo = parseInt(campo.getAttribute('data-minimo'), 10);
    function revisar() {
        if (campo.value !== '' && parseInt(campo.value, 10) < minimo) {
            campo.setCustomValidity('No puede ser menor al de la visita anterior (' + minimo.toLocaleString('es-MX') + ' km).');
        } else {
            campo.setCustomValidity('');
        }
    }
    campo.addEventListener('input', revisar);
    revisar();
});

document.querySelectorAll('form').forEach(function (formulario) {
    formulario.addEventListener('submit', function (evento) {
        formulario.querySelectorAll('input[type="text"], input:not([type]), input[type="search"], textarea').forEach(function (campo) {
            campo.value = campo.value.trim();
        });
        if (!formulario.checkValidity()) {
            evento.preventDefault();
            formulario.reportValidity();
            return;
        }
        if (formulario.getAttribute('method') === 'post') {
            if (formulario.enviado) {
                evento.preventDefault();
                return;
            }
            formulario.enviado = true;
        }
    });
});

window.addEventListener('pageshow', function () {
    document.querySelectorAll('form').forEach(function (formulario) {
        formulario.enviado = false;
    });
});
