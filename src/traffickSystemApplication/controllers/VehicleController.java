package traffickSystemApplication.controllers;

import org.springframework.web.bind.annotation.*;
import traffickSystemApplication.dtos.requests.VehicleRequest;
import traffickSystemApplication.dtos.responses.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import traffickSystemApplication.dtos.responses.ViewVehicleResponse;
import traffickSystemApplication.services.VehicleService;


@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    @Autowired
    public  VehicleService vehicleServices;

    @PostMapping("/vehicleRequest")
    public VehicleResponse registerVehicle(@RequestBody VehicleRequest request){
        return vehicleServices.registerVehicle(request);
    }
    @GetMapping("/{vehicleId}")
    public ViewVehicleResponse viewVehicle(@PathVariable("vehicleId") String vehicleId){
        return vehicleServices.viewVehicle(vehicleId);
    }
    @PostMapping
    public void deleteAll(){
        return;
    }
}
