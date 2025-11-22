package net.javaguides.GEmailSender.Controller;

import net.javaguides.GEmailSender.Model.GEmailSender;
import net.javaguides.GEmailSender.Service.GEmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class GEmailSenderController
{
    @Autowired
    GEmailSenderService gEmailSenderService;

    @GetMapping("/")
    public String emailForm()
    {
        return "GEmailSenderform";
    }

    @PostMapping("/sendmail")
    @ResponseBody
    public String sendMail(@ModelAttribute GEmailSender emailSender)
    {
        gEmailSenderService.sendMail(emailSender);

        return " EMAIL SENT SUCCESSFULLY .... ";
    }
}
