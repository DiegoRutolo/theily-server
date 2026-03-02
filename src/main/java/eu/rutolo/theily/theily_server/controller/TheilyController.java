package eu.rutolo.theily.theily_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import eu.rutolo.theily.theily_server.model.Tema;
import eu.rutolo.theily.theily_server.model.TemaDiario;
import eu.rutolo.theily.theily_server.service.TemasService;
import eu.rutolo.theily.theily_server.service.exception.NoDataException;

@RestController
public class TheilyController {

	@Autowired
	private TemasService temasService;

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(Exception.class)
	public ProblemDetail handleException(Exception e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
	}

	@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
	@ExceptionHandler(NoDataException.class)
	public ProblemDetail handleException(NoDataException e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
	}

	/**
	 * Devuelve lista de temas
	 */
	@GetMapping("/tema/all")
	public List<Tema> getAllTemas() {
		return temasService.getAllTemas();
	}

	/**
	 * Crea temas nuevos. Los parámetros se reciben en el body de la petición como
	 * una lista JSON. 
	 * El id se genera automáticamente, por lo que si se recibe uno, se ignora. El nombre es obligatorio. 
	 * Si todos los objetos se crean correctamente, devuelve un código 201 (CREATED). Si la petición no es correta devuelve un error 400.
	 */
	@PostMapping("/tema/new")
	@ResponseStatus(HttpStatus.CREATED)
	public void postTema(@RequestBody List<Tema> tema) {
		temasService.saveTemas(tema);
	}

	/**
	 * Asigna un tema a una fecha concreta. Si ya hay un tema para esa fecha, lo
	 * sobreescribe. Si la petición no es correcta devuelve un error 400.
	 * Recibe un JSON con el id del tema y la fecha. El id del tema debe existir en
	 * la base de datos.
	 */
	@PostMapping("/tema/fecha")
	@ResponseStatus(HttpStatus.CREATED)
	public TemaDiario postTemaParaFecha(@RequestBody TemaDiario temaDiario) {
		return temasService.saveTemaDiario(temaDiario);
	}

	@GetMapping("/tema/diario")
	public String tema() {
		return temasService.getTemaDelDia().toString();
	}

	@GetMapping("/tema/diario/all")
	public List<TemaDiario> getMethodName() {
		return temasService.getAllTemasDiarios();
	}

}
