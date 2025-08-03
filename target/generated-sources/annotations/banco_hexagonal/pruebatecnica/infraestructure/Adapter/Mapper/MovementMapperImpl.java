package banco_hexagonal.pruebatecnica.infraestructure.Adapter.Mapper;

import banco_hexagonal.pruebatecnica.domain.Model.Account;
import banco_hexagonal.pruebatecnica.domain.Model.Client;
import banco_hexagonal.pruebatecnica.domain.Model.Movement;
import banco_hexagonal.pruebatecnica.infraestructure.Adapter.DTOs.AccountResponseDTO;
import banco_hexagonal.pruebatecnica.infraestructure.Adapter.DTOs.ClientResponseDTO;
import banco_hexagonal.pruebatecnica.infraestructure.Adapter.DTOs.MovementResponseDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-03T14:07:09-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class MovementMapperImpl implements MovementMapper {

    @Override
    public MovementResponseDTO toDto(Movement movement) {
        if ( movement == null ) {
            return null;
        }

        MovementResponseDTO movementResponseDTO = new MovementResponseDTO();

        movementResponseDTO.setAccount( accountToAccountResponseDTO( movement.getAccount() ) );
        movementResponseDTO.setMovementId( movement.getMovementId() );
        movementResponseDTO.setDate( movement.getDate() );
        movementResponseDTO.setMovementType( movement.getMovementType() );
        movementResponseDTO.setValue( movement.getValue() );
        movementResponseDTO.setBalance( movement.getBalance() );

        return movementResponseDTO;
    }

    @Override
    public List<MovementResponseDTO> toDtoList(List<Movement> movements) {
        if ( movements == null ) {
            return null;
        }

        List<MovementResponseDTO> list = new ArrayList<MovementResponseDTO>( movements.size() );
        for ( Movement movement : movements ) {
            list.add( toDto( movement ) );
        }

        return list;
    }

    protected ClientResponseDTO clientToClientResponseDTO(Client client) {
        if ( client == null ) {
            return null;
        }

        ClientResponseDTO clientResponseDTO = new ClientResponseDTO();

        clientResponseDTO.setName( client.getName() );
        clientResponseDTO.setNumberId( client.getNumberId() );

        return clientResponseDTO;
    }

    protected AccountResponseDTO accountToAccountResponseDTO(Account account) {
        if ( account == null ) {
            return null;
        }

        AccountResponseDTO accountResponseDTO = new AccountResponseDTO();

        accountResponseDTO.setClient( clientToClientResponseDTO( account.getClient() ) );
        accountResponseDTO.setAccountNumber( account.getAccountNumber() );
        accountResponseDTO.setBalance( account.getInitialBalance() );
        accountResponseDTO.setAccountType( account.getAccountType() );

        return accountResponseDTO;
    }
}
