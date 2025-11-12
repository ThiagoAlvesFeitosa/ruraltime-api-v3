package br.com.ruraltime.ruraltime_api.controllers;

import br.com.ruraltime.ruraltime_api.dto.xai.XaiRequest;
import br.com.ruraltime.ruraltime_api.dto.xai.XaiResponse;
import br.com.ruraltime.ruraltime_api.services.XaiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analysis")
public class XaiController {

    private final XaiService xai;

    public XaiController(XaiService xai) {
        this.xai = xai;
    }

    @PostMapping("/xai")
    public XaiResponse explain(@RequestBody XaiRequest req) {
        return xai.explain(req);
    }
}
