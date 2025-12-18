$(document).ready(function() {
  $(".pagecharge").not("#pageContent").hide();

    $('#loadPage1').click(function(e) {
      e.preventDefault(); // Empêche le comportement par défaut du lien
      $(".pagecharge").hide();
      $('#pageContent').show();
    });

    $('#loadPage2').click(function(e) {
      e.preventDefault(); // Empêche le comportement par défaut du lien
      $(".pagecharge").hide();
      $('#pageContent2').show();
    });

    $('#loadPage3').click(function(e) {
        e.preventDefault(); // Empêche le comportement par défaut du lien
        $(".pagecharge").hide();
        $('#pageContent3').show();
      });
      
      $('#loadPage6').click(function(e) {
        e.preventDefault(); // Empêche le comportement par défaut du lien
        $(".pagecharge").hide();
        $('#pageContent6').show();
      });

      $('#loadPage7').click(function(e) {
        e.preventDefault(); // Empêche le comportement par défaut du lien
        $(".pagecharge").hide();
        $('#pageContent7').show();
      });
  });

// afficher le formulaire de message
function afficherFormulaire() {
    document.getElementById("monFormulaire").style.display = "block";
}
function fermerFormulaire() {
    document.getElementById("monFormulaire").style.display = "none";
}
function afficherFormulaire2() {
  document.getElementById("monFormulaire2").style.display = "block";
}
function fermerFormulaire2() {
  document.getElementById("monFormulaire2").style.display = "none";
}
function goBack(){
    window.history.back();
}