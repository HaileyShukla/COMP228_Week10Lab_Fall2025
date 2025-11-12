package application;

import java.time.LocalDate;

public class Applicant {
    private String fullName;
    private String addressLine;
    private String contactNumber;
    private String email;
    private String education;
    private String gender;           // male, female, or other
    private LocalDate dateAvailable;
    private String desiredPosition;
    private Double desiredSalary;    // nullable
    private boolean authorizedWork;
    private boolean hasRelatives;
    private String relativesDetail;
    private String signatureText;

    //getters & setters
    public String getFullName() { 
    	return fullName; 
    }
    
    public void setFullName(String fullName) { 
    	this.fullName = fullName; 
    }

    public String getAddressLine() { 
    	return addressLine; 
    }
    
    public void setAddressLine(String addressLine) { 
    	this.addressLine = addressLine; 
    }

    public String getContactNumber() { 
    	return contactNumber; 
    }
    
    public void setContactNumber(String contactNumber) { 
    	this.contactNumber = contactNumber; 
    }

    public String getEmail() { 
    	return email; 
    }
    
    public void setEmail(String email) { 
    	this.email = email; 
    }

    public String getEducation() { 
    	return education; 
    }
    
    public void setEducation(String education) { 
    	this.education = education; 
    }

    public String getGender() { 
    	return gender; 
    }
    
    public void setGender(String gender) { 
    	this.gender = gender; 
    }

    public LocalDate getDateAvailable() { 
    	return dateAvailable; 
    }
    public void setDateAvailable(LocalDate dateAvailable) { 
    	this.dateAvailable = dateAvailable; 
    }

    public String getDesiredPosition() { 
    	return desiredPosition; 
    }
    public void setDesiredPosition(String desiredPosition) { 
    	this.desiredPosition = desiredPosition; 
    }

    public Double getDesiredSalary() { 
    	return desiredSalary; 
    }
    public void setDesiredSalary(Double desiredSalary) { 
    	this.desiredSalary = desiredSalary; 
    }

    public boolean isAuthorizedWork() { 
    	return authorizedWork; 
    }
    
    public void setAuthorizedWork(boolean authorizedWork) { 
    	this.authorizedWork = authorizedWork; 
    }

    public boolean isHasRelatives() { 
    	return hasRelatives; 
    }
   
    public void setHasRelatives(boolean hasRelatives) { 
    	this.hasRelatives = hasRelatives; 
    }

    public String getRelativesDetail() { 
    	return relativesDetail; 
    }
    
    public void setRelativesDetail(String relativesDetail) { 
    	this.relativesDetail = relativesDetail; 
    }

    public String getSignatureText() { 
    	return signatureText; 
    }
   
    public void setSignatureText(String signatureText) { 
    	this.signatureText = signatureText; 
    }
}
