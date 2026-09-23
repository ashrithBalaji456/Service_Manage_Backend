package com.example.servicemanager.config;

import com.example.servicemanager.entity.ServiceCategory;
import com.example.servicemanager.enums.VehicleType;
import com.example.servicemanager.repository.ServiceCategoryRepository;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CategoryDataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(CategoryDataInitializer.class);

    private final ServiceCategoryRepository categoryRepository;

    public CategoryDataInitializer(ServiceCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        seedDefaultCategories();
    }

    private void seedDefaultCategories() {
        List<ServiceCategory> defaultCategories = Arrays.asList(
                // --- Car Major Categories ---
                new ServiceCategory("Engine", VehicleType.CAR,
                        "Engine oil, oil filter, spark plugs, timing belt, tuning, head gasket", false),
                new ServiceCategory("Tires & Wheels", VehicleType.CAR,
                        "Tire replacement, wheel alignment, wheel balancing, rim repair", false),
                new ServiceCategory("Dashboard & Interior", VehicleType.CAR,
                        "Infotainment, dashboard electronics, AC vents, instrument cluster, upholstery", false),
                new ServiceCategory("Brakes", VehicleType.CAR,
                        "Brake pads, brake discs/rotors, brake fluid, calipers, handbrake cable", false),
                new ServiceCategory("Battery & Electrical", VehicleType.CAR,
                        "Battery replacement, alternator, wiring harness, headlights, fuses", false),
                new ServiceCategory("Suspension & Steering", VehicleType.CAR,
                        "Shock absorbers, struts, power steering fluid, tie rods, bushings", false),
                new ServiceCategory("Transmission & Clutch", VehicleType.CAR,
                        "Clutch plate, gearbox oil, transmission servicing, flywheel", false),
                new ServiceCategory("Air Conditioning & Climate", VehicleType.CAR,
                        "AC compressor, refrigerant gas refill, cabin filter, condenser", false),
                new ServiceCategory("Fluids & Filters", VehicleType.CAR,
                        "Coolant flush, windshield washer fluid, fuel filter, engine air filter", false),
                new ServiceCategory("Body & Exterior", VehicleType.CAR,
                        "Wipers, mirrors, denting & painting, detailing & washing", false),

                // --- Bike Major Categories ---
                new ServiceCategory("Engine", VehicleType.BIKE,
                        "Engine oil, oil filter, spark plug, valve clearance adjustment, carburetor / EFI tuning", false),
                new ServiceCategory("Tires & Wheels", VehicleType.BIKE,
                        "Front/rear tire replacement, wheel spoke truing, wheel bearings", false),
                new ServiceCategory("Dashboard & Console", VehicleType.BIKE,
                        "Digital speedometer, instrument console, handlebar switches, mirrors", false),
                new ServiceCategory("Brakes", VehicleType.BIKE,
                        "Front disc brake pads, rear drum brake shoes, brake lever & master cylinder fluid", false),
                new ServiceCategory("Chain & Sprocket", VehicleType.BIKE,
                        "Drive chain cleaning, lubrication, slack adjustment, front/rear sprocket set", false),
                new ServiceCategory("Battery & Electrical", VehicleType.BIKE,
                        "Battery replacement, headlight bulb, turn indicators, horn, spark coil", false),
                new ServiceCategory("Suspension & Forks", VehicleType.BIKE,
                        "Front telescopic fork oil & oil seals, rear monoshock / twin shock absorbers", false),
                new ServiceCategory("Clutch & Cables", VehicleType.BIKE,
                        "Clutch cable, accelerator/throttle cable, clutch friction plates", false),
                new ServiceCategory("Fuel System & Air Filter", VehicleType.BIKE,
                        "Air filter cleaning/replacement, fuel tank flush, fuel lines", false),
                new ServiceCategory("Body & Exhaust", VehicleType.BIKE,
                        "Exhaust pipe/muffler, crash guard, side/main stand, chain cover, wash & polish", false)
        );

        for (ServiceCategory category : defaultCategories) {
            if (!categoryRepository.existsByNameIgnoreCaseAndVehicleType(category.getName(), category.getVehicleType())) {
                categoryRepository.save(category);
                logger.info("Initialized default service category: {} for {}", category.getName(), category.getVehicleType());
            }
        }
    }
}
