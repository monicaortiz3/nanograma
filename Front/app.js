

const campoEntrada = document.querySelector('.entrada');
const botonEnviar = document.querySelector('.btn');
const resultado = document.getElementById('responseBox');

let numeros = "";
campoEntrada.addEventListener('input', (event) => {
    numeros = event.target.value;
    // console.log(numeros);
});

botonEnviar.addEventListener('click', () => {
    numeros = numeros.replace('[', '').replace(']', '');
    numeros = "[" + numeros + "]";
    let numerosJSON = JSON.parse(numeros);
    callApi(numerosJSON);   
});



async function callApi(numerosJSON) {
    try {

        console.log("Se llamara a la api")
    const response = await fetch('http://localhost:8081/api/v1/nanograma', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(numerosJSON)
    });

    const data = await response.json();
    resultado.textContent = data;
     console.log("Se llamo a la api")

  } catch (error) {
    console.error(error);
  }
}

