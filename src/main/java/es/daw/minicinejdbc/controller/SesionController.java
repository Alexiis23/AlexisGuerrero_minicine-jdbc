package es.daw.minicinejdbc.controller;

import es.daw.minicinejdbc.dto.FiltrosDto;
import es.daw.minicinejdbc.dto.SalaDto;
import es.daw.minicinejdbc.dto.SesionDto;
import es.daw.minicinejdbc.exception.CodigoDuplicadoException;
import es.daw.minicinejdbc.exception.SesionCompletaException;
import es.daw.minicinejdbc.mapper.SalaMapper;
import es.daw.minicinejdbc.mapper.SesionMapper;
import es.daw.minicinejdbc.model.Sesion;
import es.daw.minicinejdbc.service.SalaService;
import es.daw.minicinejdbc.service.SesionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/sesiones")
@RequiredArgsConstructor
public class SesionController {

    private final SesionService sesionService;
    private final SalaService salaService;
    private final SesionMapper sesionMapper;
    private final SalaMapper salaMapper;

    /** Disponible en todas las vistas de este controlador, también al volver con errores. */
    @ModelAttribute("salas")
    public List<SalaDto> salas() {
        return salaService.listar().stream()
                .map(salaMapper::toDto)
                .toList();
    }

    // READ: listado de todas las sesiones

     @GetMapping
     public String listar(@Valid @ModelAttribute("filtro") FiltrosDto filtro,
                          BindingResult result,
                          Model model) {
            Integer mostrar = filtro.getMostrar();
            String ordenarPor = filtro.getOrdenarPor();
            boolean descendente = filtro.isDescendente();
            boolean soloFinDeSemana = filtro.isSoloFinDeSemana();

         // Los filtros inválidos se muestran junto al campo, pero no se oculta el listado.
         List<SesionDto> sesiones = sesionService.listar(
                         mostrar,
                         ordenarPor,
                         descendente,
                         soloFinDeSemana).stream()
                 .map(sesionMapper::toDto).toList();
         model.addAttribute("sesiones", sesiones);

         return "sesiones/lista";
     }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("sesionDto", new SesionDto());
        return "sesiones/formulario";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        Sesion sesion = sesionService.buscarPorCodigo(codigo);   // 404 si no existe
        model.addAttribute("sesionDto", sesionMapper.toDto(sesion));
        return "sesiones/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute SesionDto sesionDto,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "sesiones/formulario";
        }

        Sesion sesion = sesionMapper.toModelEntity(sesionDto);

        if (sesionDto.isEdicion()) {
            Sesion actualizada = sesionService.actualizar(sesion);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Sesión " + actualizada.getCodigo() + " actualizada");
        } else {
            try {
                Sesion creada = sesionService.crear(sesion);
                redirectAttributes.addFlashAttribute("mensaje",
                        "Sesión " + creada.getCodigo() + " creada");
            } catch (CodigoDuplicadoException e) {
                // Regla de negocio: se muestra junto al campo, sin perder los datos
                result.rejectValue("codigo", "sesion.codigo.duplicado", "Ya existe una sesión con ese código");
                return "sesiones/formulario";
            }
        }

        return "redirect:/sesiones";
    }

    @PostMapping("/borrar/{codigo}")
    public String borrar(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {
        sesionService.borrar(codigo);
        redirectAttributes.addFlashAttribute("mensaje", "Sesión " + codigo + " borrada");
        return "redirect:/sesiones";
    }

    @PostMapping("/vender/{codigo}")
    public String vender(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {
        try {
            Sesion sesion = sesionService.vender(codigo);
            redirectAttributes.addFlashAttribute("mensaje", "Entrada vendida para la sesión: " + sesion.getPelicula());
        } catch (SesionCompletaException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/sesiones";
    }
}
