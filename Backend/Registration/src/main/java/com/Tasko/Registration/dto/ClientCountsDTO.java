package com.Tasko.Registration.dto;

public class ClientCountsDTO
{
    private Long totalClientCount;
    private Long incomeTaxClientCount;
    private Long gst_ClientCount;

	private Long mcaClientCount;

	public Long getTotalClientCount() {
		return totalClientCount;
	}

	public void setTotalClientCount(Long totalClientCount) {
		this.totalClientCount = totalClientCount;
	}

	public Long getIncomeTaxClientCount() {
		return incomeTaxClientCount;
	}

	public void setIncomeTaxClientCount(Long incomeTaxClientCount) {
		this.incomeTaxClientCount = incomeTaxClientCount;
	}

	public Long getGst_ClientCount() {
		return gst_ClientCount;
	}

	public void setGst_ClientCount(Long gst_ClientCount) {
		this.gst_ClientCount = gst_ClientCount;
	}

	public Long getMcaClientCount() {
		return mcaClientCount;
	}

	public void setMcaClientCount(Long mcaClientCount) {
		this.mcaClientCount = mcaClientCount;
	}

	public ClientCountsDTO(Long totalClientCount, Long incomeTaxClientCount, Long gst_ClientCount, Long mcaClientCount) {
		this.totalClientCount = totalClientCount;
		this.incomeTaxClientCount = incomeTaxClientCount;
		this.gst_ClientCount = gst_ClientCount;
		this.mcaClientCount = mcaClientCount;
	}

	public ClientCountsDTO() {
	}

	@Override
	public String toString() {
		return "ClientCountsDTO{" +
				"totalClientCount=" + totalClientCount +
				", incomeTaxClientCount=" + incomeTaxClientCount +
				", gst_ClientCount=" + gst_ClientCount +
				", mcaClientCount=" + mcaClientCount +
				'}';
	}
}