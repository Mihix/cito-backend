package E.commerce.site.e.commerce.dto;

import E.commerce.site.e.commerce.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class AddressDto {


    private Long id;

    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    private UserDto user;

    private  LocalDateTime createdAt;


}
//@Data:
//මෙම annotation භාවිතා කරන්නේ Lombok library එකෙන්.
// එය toString(), equals(), hashCode(), getters, setters,
// සහ constructor වැනි methods ස්වයංක්‍රීයව generate කරයි.
// මෙයින් කෝඩ් එක සරල හා කෙටි වේ


//@JsonInclude(JsonInclude.Include.NON_NULL):
//මෙම annotation භාවිතා කරන්නේ Jackson library එකෙන්.
// එය JSON එකට convert කරන විට null values ඇතුළත් නොකිරීමට සලස්වයි.
// එනම්, null වූ fields JSON එකේ දිස්වන්නේ නැත.

//@JsonIgnoreProperties(ignoreUnknown = true):
//මෙය Jackson library එකෙන් භාවිතා වේ.
// JSON එක Java object එකට convert කරන විට,
// JSON එකේ ඇති extra fields (Java class එකේ නැති fields) නොසලකා හැරීමට මෙය භාවිතා කරයි.
// මෙයින් errors අඩු වේ.