package com.eazybytes.accounts.audit;

import org.hibernate.internal.util.Optional;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

//here instaed of returning a logged in user we shall use a hardcoded value

@Component("auditAwareImpl")
public  class AuditAwareImpl implements AuditorAware<String>{

	@Override
	public java.util.Optional<String> getCurrentAuditor() {
		// TODO Auto-generated method stub
		return java.util.Optional.of("ACCOUNTS_MS");
	}
		// TODO Auto-generated constructor stub
		
		
	}


