// Définition Objet
function DragonRiderClient(apiUrl, apiKey) {
	this.apiUrl = apiUrl;
	this.apiKey = apiKey;
	console.log("Initialisation de DRAGONRIDER");
}

DragonRiderClient.prototype.generalInfos = function() {
	  console.log("Bonjour, je suis " + this.nom);
};
	
//Le constructeur Étudiant
function DragonRiderClientFille(apiUrl, apiKey, oAuth2) {
  DragonRiderClient.call(this, apiUrl, apiKey);
  this.oAuth2 = oAuth2;
}

//on remplace la méthode direBonjour pour l'étudiant
DragonRiderClientFille.prototype.generalInfos = function(){
 console.log("Override parent");
};

// Instanciation
var client = new DragonRiderClient('http://localhost:8082', null);
console.log("URL est " + client.apiUrl);
client.generalInfos();










